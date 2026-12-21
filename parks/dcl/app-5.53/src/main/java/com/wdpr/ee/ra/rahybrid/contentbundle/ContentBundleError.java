package com.wdpr.ee.ra.rahybrid.contentbundle;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ContentBundleError {
    private ContentBundleError() {
    }

    public static Exception getBundlePathUnavailableException(String str) {
        return getException("Bundle path \"" + str + "\" not available in the app or framework dependencies");
    }

    public static Exception getContentUnavailableException(String str, String str2) {
        return getException("Content for id:" + str + " not available at " + str2);
    }

    public static Exception getContentVersionUnavailableException(String str, String str2) {
        return getException("Version [" + str2 + "] of content with id:" + str + " not available");
    }

    public static Exception getSyncAlreadyInProgressException(String str) {
        return getException("Content sync already in progress for content with id:" + str);
    }

    public static Exception getManifestNotAvailableException(String str, String str2) {
        return getException("Manifest for content with id:" + str + " is not available at " + str2);
    }

    public static Exception getContentManifestInvalidException(String str, String str2) {
        return getException("Manifest at path " + str2 + " for content with id:" + str + " is invalid");
    }

    public static Exception getChecksumMismatchException(String str, String str2, String str3) {
        return getException("Checksum did not match for content at " + str + "; file: " + str2 + "; expected MD5: " + str3);
    }

    public static Exception getJWTInvalidException(String str, String str2) {
        return getException("JWT validation failed for manifest at " + str2 + " with content id:" + str);
    }

    public static Exception getPublicKeyNotFoundException(String str, String str2) {
        return getException("Public key not available at bundle path " + str2 + " for content id:" + str);
    }

    private static Exception getException(String str) {
        return new Exception(str);
    }
}
