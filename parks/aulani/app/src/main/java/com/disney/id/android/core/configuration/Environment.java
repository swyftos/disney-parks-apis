package com.disney.id.android.core.configuration;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Environment.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \r2\u00020\u0001:\u0004\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007\u0082\u0001\u0003\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/core/configuration/Environment;", "", AssuranceConstants.DeeplinkURLKeys.START_URL_QUERY_KEY_ENVIRONMENT, "", "<init>", "(Ljava/lang/String;)V", "getEnv", "()Ljava/lang/String;", "legacyComponentEnvironmentMapping", "getLegacyComponentEnvironmentMapping", "DEV", Environment.ENV_QA, "PROD", "Companion", "Lcom/disney/id/android/core/configuration/Environment$DEV;", "Lcom/disney/id/android/core/configuration/Environment$PROD;", "Lcom/disney/id/android/core/configuration/Environment$QA;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class Environment {
    public static final int $stable = 0;
    private static final String ENV_DEV = "DEV";
    private static final String ENV_PROD = "PROD";
    private static final String ENV_QA = "QA";
    private final String env;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<Environment> entries = CollectionsKt.listOf(new Environment[]{DEV.INSTANCE, QA.INSTANCE, PROD.INSTANCE});

    public /* synthetic */ Environment(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: compiled from: Environment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/configuration/Environment$DEV;", "Lcom/disney/id/android/core/configuration/Environment;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class DEV extends Environment {
        public static final int $stable = 0;
        public static final DEV INSTANCE = new DEV();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DEV)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1085813048;
        }

        public String toString() {
            return "DEV";
        }

        private DEV() {
            super("DEV", null);
        }
    }

    private Environment(String str) {
        this.env = str;
    }

    public final String getEnv() {
        return this.env;
    }

    /* JADX INFO: compiled from: Environment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/configuration/Environment$QA;", "Lcom/disney/id/android/core/configuration/Environment;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class QA extends Environment {
        public static final int $stable = 0;
        public static final QA INSTANCE = new QA();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QA)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1559047277;
        }

        public String toString() {
            return Environment.ENV_QA;
        }

        private QA() {
            super(Environment.ENV_QA, null);
        }
    }

    /* JADX INFO: compiled from: Environment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/configuration/Environment$PROD;", "Lcom/disney/id/android/core/configuration/Environment;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class PROD extends Environment {
        public static final int $stable = 0;
        public static final PROD INSTANCE = new PROD();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PROD)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -699164044;
        }

        public String toString() {
            return "PROD";
        }

        private PROD() {
            super("PROD", null);
        }
    }

    /* JADX INFO: compiled from: Environment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/core/configuration/Environment$Companion;", "", "<init>", "()V", "ENV_DEV", "", "ENV_QA", "ENV_PROD", "entries", "", "Lcom/disney/id/android/core/configuration/Environment;", "getEntries", "()Ljava/util/List;", "fromString", AssuranceConstants.DeeplinkURLKeys.START_URL_QUERY_KEY_ENVIRONMENT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<Environment> getEntries() {
            return Environment.entries;
        }

        public final Environment fromString(String env) {
            Object next;
            Intrinsics.checkNotNullParameter(env, AssuranceConstants.DeeplinkURLKeys.START_URL_QUERY_KEY_ENVIRONMENT);
            Iterator<T> it = getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Environment) next).getEnv(), env));
            Environment environment = (Environment) next;
            return environment == null ? PROD.INSTANCE : environment;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String getLegacyComponentEnvironmentMapping() throws NoWhenBranchMatchedException {
        if ((this instanceof DEV) || (this instanceof QA)) {
            return "STAGE";
        }
        if (this instanceof PROD) {
            return "PROD";
        }
        throw new NoWhenBranchMatchedException();
    }
}
