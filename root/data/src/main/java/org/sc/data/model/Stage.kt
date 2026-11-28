package org.sc.data.model

data class Stage(
    var name: String,
    var startLocation: PlaceRef,
    var endLocation: PlaceRef,
    var locations: List<PlaceRef>,
    var media: List<LinkedMedia>,
    var coordinates: List<TrailCoordinates>,
    var coordinatesLow: List<TrailCoordinates>,
    var coordinatesMedium: List<TrailCoordinates>,
    var coordinatesHigh: List<TrailCoordinates>,
    var status: TrailStatus,
    var fileDetails: FileDetails,
    var statsTrailMetadata: StatsTrailMetadata,
    var officialEta: Int,
) {
    companion object {
        const val NAME = "name"
        const val START_LOCATION = "startLocation"
        const val END_LOCATION = "endLocation"
        const val LOCATIONS = "locations"
        const val MEDIA = "media"
        const val COORDINATES = "coordinates"
        const val COORDINATES_LOW = "coordinatesLow"
        const val COORDINATES_MEDIUM = "coordinatesMedium"
        const val COORDINATES_HIGH = "coordinatesHigh"
        const val STATUS = "status"
        const val FILE_DETAILS = "fileDetails"
        const val STATS = "statsTrailMetadata"
        const val OFFICIAL_ETA = "officialEta"
    }
}