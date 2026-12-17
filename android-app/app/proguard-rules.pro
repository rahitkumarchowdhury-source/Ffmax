# Keep Jetpack DataStore and Compose rules intact
-keepclassmembers class * extends androidx.datastore.preferences.protobuf.GeneratedMessageLite {
    <fields>;
}
