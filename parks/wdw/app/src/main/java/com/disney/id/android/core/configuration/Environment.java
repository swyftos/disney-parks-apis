package com.disney.id.android.core.configuration;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \r2\u00020\u0001:\u0004\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007\u0082\u0001\u0003\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/core/configuration/Environment;", C4Constants.LogDomain.DEFAULT, "env", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getEnv", "()Ljava/lang/String;", "legacyComponentEnvironmentMapping", "getLegacyComponentEnvironmentMapping", Environment.ENV_DEV, Environment.ENV_QA, Environment.ENV_PROD, "Companion", "Lcom/disney/id/android/core/configuration/Environment$DEV;", "Lcom/disney/id/android/core/configuration/Environment$PROD;", "Lcom/disney/id/android/core/configuration/Environment$QA;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class Environment {
    public static final int $stable = 0;

    @NotNull
    private static final String ENV_DEV = "DEV";

    @NotNull
    private static final String ENV_PROD = "PROD";

    @NotNull
    private static final String ENV_QA = "QA";

    @SerializedName("env")
    @NotNull
    private final String env;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final List<Environment> entries = CollectionsKt.listOf(new Environment[]{DEV.INSTANCE, QA.INSTANCE, PROD.INSTANCE});

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/core/configuration/Environment$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "ENV_DEV", C4Constants.LogDomain.DEFAULT, "ENV_QA", "ENV_PROD", "entries", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/core/configuration/Environment;", "getEntries", "()Ljava/util/List;", "fromString", "env", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nEnvironment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Environment.kt\ncom/disney/id/android/core/configuration/Environment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Environment fromString(@NotNull String env) {
            Object next;
            Intrinsics.checkNotNullParameter(env, "env");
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

        @NotNull
        public final List<Environment> getEntries() {
            return Environment.entries;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/configuration/Environment$DEV;", "Lcom/disney/id/android/core/configuration/Environment;", "<init>", "()V", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class DEV extends Environment {
        public static final int $stable = 0;

        @NotNull
        public static final DEV INSTANCE = new DEV();

        private DEV() {
            super(Environment.ENV_DEV, null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof DEV);
        }

        public int hashCode() {
            return 1085813048;
        }

        @NotNull
        public String toString() {
            return Environment.ENV_DEV;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/configuration/Environment$PROD;", "Lcom/disney/id/android/core/configuration/Environment;", "<init>", "()V", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class PROD extends Environment {
        public static final int $stable = 0;

        @NotNull
        public static final PROD INSTANCE = new PROD();

        private PROD() {
            super(Environment.ENV_PROD, null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof PROD);
        }

        public int hashCode() {
            return -699164044;
        }

        @NotNull
        public String toString() {
            return Environment.ENV_PROD;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/configuration/Environment$QA;", "Lcom/disney/id/android/core/configuration/Environment;", "<init>", "()V", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class QA extends Environment {
        public static final int $stable = 0;

        @NotNull
        public static final QA INSTANCE = new QA();

        private QA() {
            super(Environment.ENV_QA, null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof QA);
        }

        public int hashCode() {
            return 1559047277;
        }

        @NotNull
        public String toString() {
            return Environment.ENV_QA;
        }
    }

    public /* synthetic */ Environment(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getEnv() {
        return this.env;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String getLegacyComponentEnvironmentMapping() throws NoWhenBranchMatchedException {
        if ((this instanceof DEV) || (this instanceof QA)) {
            return "STAGE";
        }
        if (this instanceof PROD) {
            return ENV_PROD;
        }
        throw new NoWhenBranchMatchedException();
    }

    private Environment(String str) {
        this.env = str;
    }
}
