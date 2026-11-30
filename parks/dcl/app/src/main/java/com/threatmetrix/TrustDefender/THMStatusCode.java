package com.threatmetrix.TrustDefender;

/* JADX INFO: loaded from: classes6.dex */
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
    private final String f1027b043404340434;

    /* JADX INFO: renamed from: bд04340434ддд, reason: contains not printable characters */
    private final String f1028b04340434;

    static {
        int iM5966b044B044B = ((m5966b044B044B() + m5964b044B044B044B()) * m5966b044B044B()) % m5963b044B044B044B044B044B();
        m5965b044B044B044B044B();
        int iM5966b044B044B2 = m5966b044B044B();
        int iM5964b044B044B044B = (iM5966b044B044B2 * (m5964b044B044B044B() + iM5966b044B044B2)) % m5963b044B044B044B044B044B();
    }

    THMStatusCode(String str, String str2) {
        this.f1028b04340434 = str;
        this.f1027b043404340434 = str2;
    }

    /* JADX INFO: renamed from: b044B044B044B044Bыы044B, reason: contains not printable characters */
    public static int m5963b044B044B044B044B044B() {
        return 2;
    }

    /* JADX INFO: renamed from: b044Bыыы044Bы044B, reason: contains not printable characters */
    public static int m5964b044B044B044B() {
        return 1;
    }

    /* JADX INFO: renamed from: bы044B044B044Bыы044B, reason: contains not printable characters */
    public static int m5965b044B044B044B044B() {
        return 0;
    }

    /* JADX INFO: renamed from: bыыыы044Bы044B, reason: contains not printable characters */
    public static int m5966b044B044B() {
        return 85;
    }

    public static THMStatusCode valueOf(String str) {
        Enum enumValueOf = Enum.valueOf(THMStatusCode.class, str);
        int iM5966b044B044B = m5966b044B044B();
        int iM5964b044B044B044B = m5964b044B044B044B();
        int iM5966b044B044B2 = m5966b044B044B();
        int iM5964b044B044B044B2 = (iM5966b044B044B2 * (m5964b044B044B044B() + iM5966b044B044B2)) % m5963b044B044B044B044B044B();
        int iM5963b044B044B044B044B044B = (iM5966b044B044B * (iM5964b044B044B044B + iM5966b044B044B)) % m5963b044B044B044B044B044B();
        return (THMStatusCode) enumValueOf;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static THMStatusCode[] valuesCustom() {
        int iM5966b044B044B = m5966b044B044B();
        int iM5964b044B044B044B = (iM5966b044B044B * (m5964b044B044B044B() + iM5966b044B044B)) % m5963b044B044B044B044B044B();
        THMStatusCode[] tHMStatusCodeArr = (THMStatusCode[]) values().clone();
        int iM5966b044B044B2 = ((m5966b044B044B() + m5964b044B044B044B()) * m5966b044B044B()) % m5963b044B044B044B044B044B();
        m5965b044B044B044B044B();
        return tHMStatusCodeArr;
    }

    public String getDesc() {
        String str = this.f1027b043404340434;
        int iM5966b044B044B = m5966b044B044B();
        if ((iM5966b044B044B * (m5964b044B044B044B() + iM5966b044B044B)) % m5963b044B044B044B044B044B() != 0) {
            int iM5966b044B044B2 = m5966b044B044B();
            int iM5964b044B044B044B = (iM5966b044B044B2 * (m5964b044B044B044B() + iM5966b044B044B2)) % m5963b044B044B044B044B044B();
        }
        return str;
    }

    @Override // java.lang.Enum
    public String toString() {
        int iM5966b044B044B = m5966b044B044B();
        int iM5964b044B044B044B = (iM5966b044B044B * (m5964b044B044B044B() + iM5966b044B044B)) % m5963b044B044B044B044B044B();
        try {
            throw null;
        } catch (Exception unused) {
            int i = 2;
            while (true) {
                try {
                    i /= 0;
                } catch (Exception unused2) {
                    return this.f1028b04340434;
                }
            }
        }
    }
}
