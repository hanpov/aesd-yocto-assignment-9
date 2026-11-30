# Builds the aesdchar driver (with llseek and the AESDCHAR_IOCSEEKTO ioctl)
# from the aesd-assignments repo (assignments 8 and 9)
# and installs an init script that loads it at boot.
SUMMARY = "AESD circular buffer character driver"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

# module must come before FILES:${PN}: module.bbclass resets FILES:${PN}
inherit module update-rc.d

SRC_URI = "git://github.com/hanpov/aesd-assignments.git;protocol=https;branch=master \
           file://aesdchar-start-stop \
          "
PV = "1.0+git"
# Keep in step with SRCREV in aesd-assignments_git.bb
SRCREV = "478e7be27652ff98f1bb1089330780dca334ecf2"

EXTRA_OEMAKE += "-C ${STAGING_KERNEL_DIR} M=${S}/aesd-char-driver"
MODULES_MODULE_SYMVERS_LOCATION = "aesd-char-driver"

# Load the driver before aesdsocket (which starts at the default S20)
INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME:${PN} = "aesdchar-start-stop"
INITSCRIPT_PARAMS:${PN} = "defaults 19"

do_install:append() {
	install -d ${D}${sysconfdir}/init.d
	install -m 0755 ${UNPACKDIR}/aesdchar-start-stop ${D}${sysconfdir}/init.d/
}

FILES:${PN} += "${sysconfdir}/init.d/aesdchar-start-stop"
