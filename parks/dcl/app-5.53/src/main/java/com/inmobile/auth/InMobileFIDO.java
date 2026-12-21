package com.inmobile.auth;

import androidx.activity.ComponentActivity;
import com.inmobile.InMobileException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rrdmyaixwdidvtq.αίίαίία;
import rrdmyaixwdidvtq.θπθθθθθ;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u0000 \u000f2\u00020\u0001:\u0003\r\u000e\u000fJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0014\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\"\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bH&¨\u0006\u0010"}, d2 = {"Lcom/inmobile/auth/InMobileFIDO;", "", "setup", "", "authenticationMode", "Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;", "startAuthentication", "userAccountId", "", "startRegistration", "username", "", "displayName", "AuthenticationMode", "Callback", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface InMobileFIDO {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: renamed from: ї045704570457їїї, reason: contains not printable characters */
    public static final int f290045704570457;

    /* JADX INFO: renamed from: ї0457її0457її, reason: contains not printable characters */
    public static final int f29104570457 = 2;

    /* JADX INFO: renamed from: її04570457їїї, reason: contains not printable characters */
    public static final int f29204570457 = 37;

    /* JADX INFO: renamed from: їїїї0457її, reason: contains not printable characters */
    public static final int f2930457 = 1;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/InMobileFIDO$AuthenticationMode;", "", "(Ljava/lang/String;I)V", "CLOUD", "EXTERNAL", "SINGLE_DEVICE", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum AuthenticationMode {
        CLOUD,
        EXTERNAL,
        SINGLE_DEVICE;

        static {
            int iM40904570457 = ((m40904570457() + m41004570457()) * m40904570457()) % m408045704570457();
            m407045704570457();
            int iM40904570458 = ((m40904570457() + m41004570457()) * m40904570457()) % m408045704570457();
            m407045704570457();
        }

        public static AuthenticationMode valueOf(String str) {
            int iM40904570457 = ((m40904570457() + m41004570457()) * m40904570457()) % m408045704570457();
            m407045704570457();
            int iM40904570458 = ((m40904570457() + m41004570457()) * m40904570457()) % m408045704570457();
            m407045704570457();
            return (AuthenticationMode) θπθθθθθ.ППП041F041F041F041F(AuthenticationMode.class, str);
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static AuthenticationMode[] valuesCustom() throws CloneNotSupportedException {
            AuthenticationMode[] authenticationModeArrValuesCustom = values();
            int iM40904570457 = ((m40904570457() + m41004570457()) * m40904570457()) % m408045704570457();
            m407045704570457();
            Object objClone = authenticationModeArrValuesCustom.clone();
            int iM40904570458 = ((m40904570457() + m41004570457()) * m40904570457()) % m408045704570457();
            m407045704570457();
            return (AuthenticationMode[]) objClone;
        }

        /* JADX INFO: renamed from: ї04570457ї0457її, reason: contains not printable characters */
        public static int m407045704570457() {
            return 0;
        }

        /* JADX INFO: renamed from: ї0457ї04570457її, reason: contains not printable characters */
        public static int m408045704570457() {
            return 2;
        }

        /* JADX INFO: renamed from: її0457ї0457її, reason: contains not printable characters */
        public static int m40904570457() {
            return 40;
        }

        /* JADX INFO: renamed from: їїї04570457її, reason: contains not printable characters */
        public static int m41004570457() {
            return 1;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\r"}, d2 = {"Lcom/inmobile/auth/InMobileFIDO$Callback;", "", "authenticationDidFail", "", "error", "Lcom/inmobile/InMobileException;", "authenticationDidSucceed", "userAccountId", "", "username", "", "registrationDidFail", "registrationDidSucceed", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Callback {
        void authenticationDidFail(InMobileException error);

        void authenticationDidSucceed(byte[] userAccountId, String username);

        void registrationDidFail(InMobileException error);

        void registrationDidSucceed(byte[] userAccountId, String username);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/inmobile/auth/InMobileFIDO$Companion;", "", "()V", "create", "Lcom/inmobile/auth/InMobileFIDO;", "activity", "Landroidx/activity/ComponentActivity;", "callback", "Lcom/inmobile/auth/InMobileFIDO$Callback;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE;

        /* JADX INFO: renamed from: ї0457045704570457її, reason: contains not printable characters */
        public static int f2940457045704570457 = 0;

        /* JADX INFO: renamed from: ї0457їїї0457ї, reason: contains not printable characters */
        public static int f29504570457 = 2;

        /* JADX INFO: renamed from: її045704570457її, reason: contains not printable characters */
        public static int f296045704570457 = 17;

        /* JADX INFO: renamed from: їїїїї0457ї, reason: contains not printable characters */
        public static int f2970457 = 1;

        static {
            int i = f296045704570457;
            int i2 = f2970457;
            int i3 = f29504570457;
            int i4 = ((i + i2) * i) % i3;
            int i5 = f2940457045704570457;
            if (i4 != i5) {
                if (((i2 + i) * i) % i3 != i5) {
                    f296045704570457 = 60;
                    f2940457045704570457 = m41104570457();
                }
                f296045704570457 = 29;
                f2940457045704570457 = 47;
            }
            $$INSTANCE = new Companion();
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: її0457її0457ї, reason: contains not printable characters */
        public static int m41104570457() {
            return 43;
        }

        public final InMobileFIDO create(ComponentActivity activity, Callback callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            return αίίαίία.Ю042EЮЮЮ042EЮ.Ј0408Ј04080408Ј0408(activity, callback);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {

        /* JADX INFO: renamed from: ї04570457її0457ї, reason: contains not printable characters */
        public static int f298045704570457 = 22;

        /* JADX INFO: renamed from: ї0457ї0457ї0457ї, reason: contains not printable characters */
        public static int f299045704570457 = 1;

        /* JADX INFO: renamed from: їїї0457ї0457ї, reason: contains not printable characters */
        public static int f30004570457 = 0;

        /* JADX INFO: renamed from: їїїї04570457ї, reason: contains not printable characters */
        public static int f30104570457 = 2;

        public static /* synthetic */ void startAuthentication$default(InMobileFIDO inMobileFIDO, byte[] bArr, int i, Object obj) {
            if (obj != null) {
                UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAuthentication");
                int i2 = f298045704570457;
                if (((f299045704570457 + i2) * i2) % f30104570457 == f30004570457) {
                    throw unsupportedOperationException;
                }
                f298045704570457 = m4120457045704570457();
                f30004570457 = 37;
                throw unsupportedOperationException;
            }
            if ((i & 1) != 0) {
                int i3 = f298045704570457;
                if (((f299045704570457 + i3) * i3) % m413045704570457() != f30004570457) {
                    f298045704570457 = 26;
                    f30004570457 = 70;
                }
                bArr = null;
            }
            inMobileFIDO.startAuthentication(bArr);
        }

        public static /* synthetic */ void startRegistration$default(InMobileFIDO inMobileFIDO, byte[] bArr, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startRegistration");
            }
            int i2 = f298045704570457;
            if (((f299045704570457 + i2) * i2) % f30104570457 != f30004570457) {
                f298045704570457 = 63;
                f30004570457 = m4120457045704570457();
            }
            if ((i & 4) != 0) {
                str2 = str;
            }
            inMobileFIDO.startRegistration(bArr, str, str2);
            int i3 = f298045704570457;
            if (((f299045704570457 + i3) * i3) % m413045704570457() != f30004570457) {
                f298045704570457 = m4120457045704570457();
                f30004570457 = 18;
            }
        }

        /* JADX INFO: renamed from: ї045704570457ї0457ї, reason: contains not printable characters */
        public static int m4120457045704570457() {
            return 72;
        }

        /* JADX INFO: renamed from: її04570457ї0457ї, reason: contains not printable characters */
        public static int m413045704570457() {
            return 2;
        }
    }

    static {
        int i = f29204570457;
        int i2 = f2930457;
        int i3 = i + i2;
        int i4 = f29104570457;
        if (((i2 + i) * i) % i4 != f290045704570457) {
            f290045704570457 = 8;
        }
        if ((i3 * i) % i4 != f290045704570457) {
            f290045704570457 = 61;
        }
    }

    void setup(AuthenticationMode authenticationMode);

    void startAuthentication(byte[] userAccountId);

    void startRegistration(byte[] userAccountId, String username, String displayName);
}
