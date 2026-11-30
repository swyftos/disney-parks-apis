package in0;

import com.disney.wdpro.commercecheckout.util.RecyclerViewConstants;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.format.DateTimeParseException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000f¨\u0006\u001d"}, d2 = {"Lin0/g;", "", "Ljava/time/Instant;", "value", "<init>", "(Ljava/time/Instant;)V", "other", "", "a", "(Lin0/g;)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/time/Instant;", "e", "()Ljava/time/Instant;", "", "c", "()J", "epochSeconds", "d", "nanosecondsOfSecond", "Companion", "kotlinx-datetime"}, k = 1, mv = {1, RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, 1}, xi = 48)
@Serializable(with = jn0.d.class)
public final class g implements Comparable<g> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final g b;

    @NotNull
    private static final g c;

    @NotNull
    private static final g d;

    @NotNull
    private static final g e;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Instant value;

    /* JADX INFO: renamed from: in0.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000fHÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin0/g$a;", "", "<init>", "()V", "", "isoString", "a", "(Ljava/lang/String;)Ljava/lang/String;", "", "epochMilliseconds", "Lin0/g;", "b", "(J)Lin0/g;", "c", "(Ljava/lang/String;)Lin0/g;", "Lkotlinx/serialization/KSerializer;", "serializer", "()Lkotlinx/serialization/KSerializer;", "kotlinx-datetime"}, k = 1, mv = {1, RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String a(String isoString) {
            int i;
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) isoString, 'T', 0, true, 2, (Object) null);
            if (iIndexOf$default != -1) {
                int length = isoString.length() - 1;
                while (true) {
                    if (length < 0) {
                        i = -1;
                        break;
                    }
                    char cCharAt = isoString.charAt(length);
                    if (cCharAt == '+' || cCharAt == '-') {
                        i = length;
                        break;
                    }
                    length--;
                }
                if (i >= iIndexOf$default && StringsKt.indexOf$default((CharSequence) isoString, AbstractJsonLexerKt.COLON, i, false, 4, (Object) null) == -1) {
                    return Intrinsics.stringPlus(isoString, ":00");
                }
            }
            return isoString;
        }

        @NotNull
        public final g b(long epochMilliseconds) {
            Instant instantOfEpochMilli = Instant.ofEpochMilli(epochMilliseconds);
            Intrinsics.checkNotNullExpressionValue(instantOfEpochMilli, "ofEpochMilli(epochMilliseconds)");
            return new g(instantOfEpochMilli);
        }

        @NotNull
        public final g c(@NotNull String isoString) {
            Intrinsics.checkNotNullParameter(isoString, "isoString");
            try {
                Instant instant = OffsetDateTime.parse(a(isoString)).toInstant();
                Intrinsics.checkNotNullExpressionValue(instant, "parse(fixOffsetRepresentation(isoString)).toInstant()");
                return new g(instant);
            } catch (DateTimeParseException e) {
                throw new c(e);
            }
        }

        @NotNull
        public final KSerializer<g> serializer() {
            return jn0.d.a;
        }

        private Companion() {
        }
    }

    static {
        Instant instantOfEpochSecond = Instant.ofEpochSecond(-3217862419201L, 999999999L);
        Intrinsics.checkNotNullExpressionValue(instantOfEpochSecond, "ofEpochSecond(DISTANT_PAST_SECONDS, 999_999_999)");
        b = new g(instantOfEpochSecond);
        Instant instantOfEpochSecond2 = Instant.ofEpochSecond(3093527980800L, 0L);
        Intrinsics.checkNotNullExpressionValue(instantOfEpochSecond2, "ofEpochSecond(DISTANT_FUTURE_SECONDS, 0)");
        c = new g(instantOfEpochSecond2);
        Instant instant = Instant.MIN;
        Intrinsics.checkNotNullExpressionValue(instant, "MIN");
        d = new g(instant);
        Instant instant2 = Instant.MAX;
        Intrinsics.checkNotNullExpressionValue(instant2, "MAX");
        e = new g(instant2);
    }

    public g(@NotNull Instant instant) {
        Intrinsics.checkNotNullParameter(instant, "value");
        this.value = instant;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NotNull g other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.value.compareTo(other.value);
    }

    public final long c() {
        return this.value.getEpochSecond();
    }

    public final int d() {
        return this.value.getNano();
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Instant getValue() {
        return this.value;
    }

    public boolean equals(@Nullable Object other) {
        if (this != other) {
            return (other instanceof g) && Intrinsics.areEqual(this.value, ((g) other).value);
        }
        return true;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    @NotNull
    public String toString() {
        String string = this.value.toString();
        Intrinsics.checkNotNullExpressionValue(string, "value.toString()");
        return string;
    }
}
