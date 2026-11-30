package p000;

import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import kotlin.Metadata;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϏκκκκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/soft/migration/Migrator;", "", "migrate", "Lcom/assaabloy/mobilekeys/api/internal/soft/migration/Migrator$Result;", "Result", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
public interface InterfaceC0255 {

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϏκκκκ$κϏϏκκκκ, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/soft/migration/Migrator$Result;", "", "(Ljava/lang/String;I)V", "SKIPPED", "OK", "ERROR", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
    public enum EnumC0256 {
        f855043B043B,
        f856043B043B,
        f854043B043B043B;

        static {
            int iM1131045804580458 = ((m1131045804580458() + m11300458045804580458()) * m1131045804580458()) % m112804580458045804580458();
            m11290458045804580458();
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static EnumC0256[] valuesCustom() {
            int i = 3;
            while (true) {
                try {
                    i /= 0;
                } catch (Exception unused) {
                    return (EnumC0256[]) values().clone();
                }
            }
        }

        /* JADX INFO: renamed from: ј045804580458ј04580458, reason: contains not printable characters */
        public static int m112804580458045804580458() {
            return 2;
        }

        /* JADX INFO: renamed from: ј0458ј0458ј04580458, reason: contains not printable characters */
        public static int m11290458045804580458() {
            return 0;
        }

        /* JADX INFO: renamed from: јј04580458ј04580458, reason: contains not printable characters */
        public static int m11300458045804580458() {
            return 1;
        }

        /* JADX INFO: renamed from: јјј0458ј04580458, reason: contains not printable characters */
        public static int m1131045804580458() {
            return 75;
        }
    }

    /* JADX INFO: renamed from: Њ040A040A040AЊЊЊ, reason: contains not printable characters */
    EnumC0256 mo1127040A040A040A() throws ApiException;
}
