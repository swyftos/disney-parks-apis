package com.threatmetrix.TrustDefender;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public enum THMStatusCode {
    THM_NotYet("Not Yet", "Profile request has started successfully but has not completed"),
    THM_OK("Okay", "Completed, No errors"),
    THM_Connection_Error("Connection Error", "There was a connection issue, profiling aborted"),
    THM_HostNotFound_Error("Host Not Found", "Unable to resolve the host name"),
    THM_NetworkTimeout_Error("Network Timeout", "Communications layer timed out"),
    THM_Internal_Error("Internal Error", "Internal Error, profiling incomplete or interrupted"),
    THM_HostVerification_Error("Host Verification Error", "Certificate verification failure! Potential MITM attack"),
    THM_Interrupted_Error("Interrupted", "Request was cancelled"),
    THM_ConfigurationError("Configuration Error", "Failed to retrieve configuration from server"),
    THM_PartialProfile("Partial Profile", "Connection error, only partial profile completed"),
    THM_Blocked("Profiling is blocked", "Profiling is blocked.(Screen is off)"),
    THM_EndNotifier_NotFound("EndNotifier not found", "EndNotifier is mandatory in profile request"),
    THM_In_Quiet_Period("In Quiet Period", "Profiling is blocked (In Quiet Period)"),
    THM_Certificate_Mismatch("Certificate Mismatch", "The pinned certificate does not match the server's certificate"),
    THM_StrongAuth_Failed("Registration failed", "System has rejected Registration attempt"),
    THM_StrongAuth_Cancelled("Registration was cancelled", "User has chosen not to proceed with Registration"),
    THM_StrongAuth_Unsupported("Strong Auth Method Unsupported", "Hardware/OS does not support this functionality."),
    THM_ProfileTimeout_Error("Profile Timeout", "Profiling timed out");


    /* JADX INFO: renamed from: b043404340434ддд, reason: contains not printable characters */
    private final String f986b043404340434;

    /* JADX INFO: renamed from: bд04340434ддд, reason: contains not printable characters */
    private final String f987b04340434;

    static {
        int iM1125b044B044B = ((m1125b044B044B() + m1123b044B044B044B()) * m1125b044B044B()) % m1122b044B044B044B044B044B();
        m1124b044B044B044B044B();
        int iM1125b044B044B2 = m1125b044B044B();
        int iM1123b044B044B044B = (iM1125b044B044B2 * (m1123b044B044B044B() + iM1125b044B044B2)) % m1122b044B044B044B044B044B();
    }

    THMStatusCode(String str, String str2) {
        this.f987b04340434 = str;
        this.f986b043404340434 = str2;
    }

    /* JADX INFO: renamed from: b044B044B044B044Bыы044B, reason: contains not printable characters */
    public static int m1122b044B044B044B044B044B() {
        return 2;
    }

    /* JADX INFO: renamed from: b044Bыыы044Bы044B, reason: contains not printable characters */
    public static int m1123b044B044B044B() {
        return 1;
    }

    /* JADX INFO: renamed from: bы044B044B044Bыы044B, reason: contains not printable characters */
    public static int m1124b044B044B044B044B() {
        return 0;
    }

    /* JADX INFO: renamed from: bыыыы044Bы044B, reason: contains not printable characters */
    public static int m1125b044B044B() {
        return 85;
    }

    public static THMStatusCode valueOf(String str) {
        Enum enumValueOf = Enum.valueOf(THMStatusCode.class, str);
        int iM1125b044B044B = m1125b044B044B();
        int iM1123b044B044B044B = m1123b044B044B044B();
        int iM1125b044B044B2 = m1125b044B044B();
        int iM1123b044B044B044B2 = (iM1125b044B044B2 * (m1123b044B044B044B() + iM1125b044B044B2)) % m1122b044B044B044B044B044B();
        int iM1122b044B044B044B044B044B = (iM1125b044B044B * (iM1123b044B044B044B + iM1125b044B044B)) % m1122b044B044B044B044B044B();
        return (THMStatusCode) enumValueOf;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static THMStatusCode[] valuesCustom() {
        int iM1125b044B044B = m1125b044B044B();
        int iM1123b044B044B044B = (iM1125b044B044B * (m1123b044B044B044B() + iM1125b044B044B)) % m1122b044B044B044B044B044B();
        THMStatusCode[] tHMStatusCodeArr = (THMStatusCode[]) values().clone();
        int iM1125b044B044B2 = ((m1125b044B044B() + m1123b044B044B044B()) * m1125b044B044B()) % m1122b044B044B044B044B044B();
        m1124b044B044B044B044B();
        return tHMStatusCodeArr;
    }

    public String getDesc() {
        String str = this.f986b043404340434;
        int iM1125b044B044B = m1125b044B044B();
        if ((iM1125b044B044B * (m1123b044B044B044B() + iM1125b044B044B)) % m1122b044B044B044B044B044B() != 0) {
            int iM1125b044B044B2 = m1125b044B044B();
            int iM1123b044B044B044B = (iM1125b044B044B2 * (m1123b044B044B044B() + iM1125b044B044B2)) % m1122b044B044B044B044B044B();
        }
        return str;
    }

    @Override // java.lang.Enum
    public String toString() {
        int iM1125b044B044B = m1125b044B044B();
        int iM1123b044B044B044B = (iM1125b044B044B * (m1123b044B044B044B() + iM1125b044B044B)) % m1122b044B044B044B044B044B();
        try {
            throw null;
        } catch (Exception unused) {
            int i = 2;
            while (true) {
                try {
                    i /= 0;
                } catch (Exception unused2) {
                    return this.f987b04340434;
                }
            }
        }
    }
}
