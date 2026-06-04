package audio.utils


internal const val RECORDING_PREFIX = "recording_"
internal const val IMPORTING_PREFIX = "importing_"
internal const val RECORDING_EXTENSION = ".flac"
internal const val DATE_TIME_PATTERN = "yyyy-MM-dd_HH-mm-ss"

expect fun deleteFile(filePath: String): Boolean
expect fun fileExists(filePath: String): Boolean
