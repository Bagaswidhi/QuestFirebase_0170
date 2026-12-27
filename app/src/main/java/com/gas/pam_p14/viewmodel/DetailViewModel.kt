package com.gas.pam_p14.viewmodel

import com.gas.pam_p14.modeldata.Siswa


sealed interface StatusUIDetail {
    data class Success(val satusiswa: Siswa?) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

class DetailViewModel {
}