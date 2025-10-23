inherit setuptools
require python-numpy.inc

RDEPENDS:${PN}:class-target:append = " \
    ${PYTHON_PN}-subprocess \
"
