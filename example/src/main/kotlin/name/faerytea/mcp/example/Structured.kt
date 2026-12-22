package name.faerytea.mcp.example

import kotlinx.serialization.Serializable
import name.faerytea.mcp.annotations.Description
import name.faerytea.mcp.annotations.SafeTool
import kotlin.math.sqrt

@Serializable
//@kotlinx.schema.Schema(withSchemaObject = true) // See Option 1 in build.gradle
data class Vec3(val x: Double, val y: Double, val z: Double)

/**
 * Sum of 3D vectors
 */
@SafeTool
fun vecSum(
    @Description("Array of vectors")
    vectors: ArrayList<Vec3>
): String {
    var x = 0.0; var y = 0.0; var z = 0.0
    for ([xi, yi, zi] in vectors) {
        x += xi; y += yi; z += zi
    }
    return Vec3(x, y, z).toString()
}

/**
 * Vector multiplication
 */
@SafeTool
fun vecMul(
    a: Vec3,
    b: Vec3,
): String = Vec3(a.y*b.z - a.z*b.y, a.z*b.x - a.x*b.z, a.x*b.y - a.y*b.x).toString()

/**
 * Length of the vector
 */
@SafeTool
fun vecMod(
    vec: Vec3
) = with(vec) { sqrt(x*x + y*y + z*z ) }.toString()
