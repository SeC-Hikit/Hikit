package org.sc.data.model

import java.util.*

data class Itinerary(
    var id: String,
    var name: String,
    var description: String,
    var subheading: String,
    var preparationLevel: String,
    var typeOfItinerary: List<String>,
    var seasonality: List<Season>,
    var stages: List<Stage>,
    var geoLineString: GeoLineString,
    var lastUpdate: Date,
    var insertedDate: Date,


) {

    companion object {
        const val ID = "_id"
        const val NAME = "name"
        const val DESCRIPTION = "description"
        const val SUB_HEADING = "subheading"
        const val PREPARATION_LEVEL = "preparationLevel"
        const val TYPE = "typeOfItinerary"
        const val SEASONALITY = "seasonality"
        const val GEOLINESTRING = "geolineString"
        const val STAGES = "stages"
        const val LAST_UPDATE = "lastUpdate"
        const val INSERTED_DATE = "insertedDate"
    }
}
