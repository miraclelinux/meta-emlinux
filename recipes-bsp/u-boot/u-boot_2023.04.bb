#
# Copyright (c) Cybertrust Japan Co., Ltd.
#
# SPDX-License-Identifier: MIT
#

FILESPATH:append := ":${FILE_DIRNAME}/files"

inherit u-boot

MAINTAINER = "Kazunori Kobayashi <kazunori.kobayashi@miraclelinux.com>"

SRC_URI += " \
    https://git.u-boot-project.org/u-boot/u-boot/-/releases/v${PV}/downloads/u-boot-${PV}.tar.bz2"

SRC_URI[sha256sum] = "e31cac91545ff41b71cec5d8c22afd695645cd6e2a442ccdacacd60534069341"

LICENSE = "bzip2-1.0.6 & GPL-2.0 & GPL-2.0+ & LGPL-2.0+ & LGPL-2.1+ & GPL-2.0-or-later WITH eCos-exception-2.0 & BSD-2-Clause & BSD-3-Clause & IBM-pibs & ISC & MIT & OFL-1.1 & X11"
DEBIAN_BUILD_DEPENDS .= ",\
    libssl-dev, \
    libssl-dev:native"

S = "${WORKDIR}/u-boot-${PV}"

do_prepare_build() {
    cp -r ${WORKDIR}/debian ${S}/

    deb_add_changelog

    rm -f ${S}/debian/u-boot.install
    for bin in ${U_BOOT_BIN_INSTALL}; do
        echo "$bin /usr/lib/u-boot/${MACHINE}" >> \
            ${S}/debian/u-boot.install
    done

    echo "tools/env/libubootenv.a usr/lib" > \
        ${S}/debian/u-boot-dev.install

    if [ "${U_BOOT_TOOLS_PACKAGE}" = "1" ]; then
        cat <<EOF >>${S}/debian/control

Package: u-boot-tools
Architecture: linux-any
Depends: \${shlibs:Depends}, \${misc:Depends}
Description: ${DESCRIPTION}, companion tools
EOF
    fi
}
