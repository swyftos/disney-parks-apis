package r30;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0005\t\n\u000b\f\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0005\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lr30/a;", "", "<init>", "()V", "", "documentId", "", "a", "(Ljava/lang/String;)Z", "d", "e", "c", "b", "Lr30/a$a;", "Lr30/a$b;", "Lr30/a$c;", "Lr30/a$d;", "Lr30/a$e;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class a {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: r30.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lr30/a$a;", "Lr30/a;", "<init>", "()V", "", "documentId", "", "a", "(Ljava/lang/String;)Z", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0040a extends a {
        public static final int $stable = 0;

        @NotNull
        public static final C0040a INSTANCE = new C0040a();

        private C0040a() {
            super(null);
        }

        @Override // r30.a
        public boolean a(@NotNull String documentId) {
            Intrinsics.checkNotNullParameter(documentId, "documentId");
            return documentId.length() > 0;
        }
    }

    /* JADX INFO: renamed from: r30.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u0015"}, d2 = {"Lr30/a$b;", "Lr30/a;", "", "substring", "<init>", "(Ljava/lang/String;)V", "documentId", "", "a", "(Ljava/lang/String;)Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSubstring", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Contains extends a {
        public static final int $stable = 0;

        @NotNull
        private final String substring;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Contains(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "substring");
            this.substring = str;
        }

        @Override // r30.a
        public boolean a(@NotNull String documentId) {
            Intrinsics.checkNotNullParameter(documentId, "documentId");
            return StringsKt.contains$default(documentId, this.substring, false, 2, (Object) null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Contains) && Intrinsics.areEqual(this.substring, ((Contains) other).substring);
        }

        public int hashCode() {
            return this.substring.hashCode();
        }

        @NotNull
        public String toString() {
            return "Contains(substring=" + this.substring + ")";
        }
    }

    /* JADX INFO: renamed from: r30.a$c, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u0015"}, d2 = {"Lr30/a$c;", "Lr30/a;", "", "suffix", "<init>", "(Ljava/lang/String;)V", "documentId", "", "a", "(Ljava/lang/String;)Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSuffix", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EndsWith extends a {
        public static final int $stable = 0;

        @NotNull
        private final String suffix;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EndsWith(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "suffix");
            this.suffix = str;
        }

        @Override // r30.a
        public boolean a(@NotNull String documentId) {
            Intrinsics.checkNotNullParameter(documentId, "documentId");
            return StringsKt.endsWith$default(documentId, this.suffix, false, 2, (Object) null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EndsWith) && Intrinsics.areEqual(this.suffix, ((EndsWith) other).suffix);
        }

        public int hashCode() {
            return this.suffix.hashCode();
        }

        @NotNull
        public String toString() {
            return "EndsWith(suffix=" + this.suffix + ")";
        }
    }

    /* JADX INFO: renamed from: r30.a$d, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u0015"}, d2 = {"Lr30/a$d;", "Lr30/a;", "", "literal", "<init>", "(Ljava/lang/String;)V", "documentId", "", "a", "(Ljava/lang/String;)Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLiteral", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EqualsLiteral extends a {
        public static final int $stable = 0;

        @NotNull
        private final String literal;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EqualsLiteral(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "literal");
            this.literal = str;
        }

        @Override // r30.a
        public boolean a(@NotNull String documentId) {
            Intrinsics.checkNotNullParameter(documentId, "documentId");
            return Intrinsics.areEqual(documentId, this.literal);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EqualsLiteral) && Intrinsics.areEqual(this.literal, ((EqualsLiteral) other).literal);
        }

        public int hashCode() {
            return this.literal.hashCode();
        }

        @NotNull
        public String toString() {
            return "EqualsLiteral(literal=" + this.literal + ")";
        }
    }

    /* JADX INFO: renamed from: r30.a$e, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u0015"}, d2 = {"Lr30/a$e;", "Lr30/a;", "", "prefix", "<init>", "(Ljava/lang/String;)V", "documentId", "", "a", "(Ljava/lang/String;)Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrefix", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StartsWith extends a {
        public static final int $stable = 0;

        @NotNull
        private final String prefix;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartsWith(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "prefix");
            this.prefix = str;
        }

        @Override // r30.a
        public boolean a(@NotNull String documentId) {
            Intrinsics.checkNotNullParameter(documentId, "documentId");
            return StringsKt.startsWith$default(documentId, this.prefix, false, 2, (Object) null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StartsWith) && Intrinsics.areEqual(this.prefix, ((StartsWith) other).prefix);
        }

        public int hashCode() {
            return this.prefix.hashCode();
        }

        @NotNull
        public String toString() {
            return "StartsWith(prefix=" + this.prefix + ")";
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract boolean a(@NotNull String documentId);

    private a() {
    }
}
