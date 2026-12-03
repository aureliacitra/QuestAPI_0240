package com.example.prak9.uicontroller.route

import com.example.prak9.R

object DestinasiEdit: DestinasiNavigasi  {
        override val route = "detail_siswa"

        override val titleRes = R.string.edit_siswa

        const val itemIdArg = "idSiswa"

        val routeWithArgs = "$route/{$itemIdArg}"
}