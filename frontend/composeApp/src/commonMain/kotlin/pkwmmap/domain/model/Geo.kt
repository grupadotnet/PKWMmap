package pkwmmap.domain.model

/** A WGS84 coordinate (the same datum used by GPS and OpenStreetMap). */
data class GeoPoint(val latitude: Double, val longitude: Double)

data class GeoBounds(
    val minLat: Double,
    val minLon: Double,
    val maxLat: Double,
    val maxLon: Double,
) {
    fun contains(point: GeoPoint, marginDegrees: Double = 0.0): Boolean =
        point.latitude in (minLat - marginDegrees)..(maxLat + marginDegrees) &&
            point.longitude in (minLon - marginDegrees)..(maxLon + marginDegrees)
}
