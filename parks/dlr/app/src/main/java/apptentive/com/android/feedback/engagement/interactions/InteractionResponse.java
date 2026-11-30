package apptentive.com.android.feedback.engagement.interactions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse;", "", "()V", "IdResponse", "LongResponse", "OtherResponse", "StringResponse", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse$IdResponse;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse$LongResponse;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse$OtherResponse;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse$StringResponse;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class InteractionResponse {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse$IdResponse;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse;", "id", "", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class IdResponse extends InteractionResponse {

        @NotNull
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IdResponse(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "id");
            this.id = str;
        }

        public static /* synthetic */ IdResponse copy$default(IdResponse idResponse, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = idResponse.id;
            }
            return idResponse.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final IdResponse copy(@NotNull String id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            return new IdResponse(id2);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IdResponse) && Intrinsics.areEqual(this.id, ((IdResponse) other).id);
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "IdResponse(id=" + this.id + ')';
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse$LongResponse;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse;", "response", "", "(J)V", "getResponse", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class LongResponse extends InteractionResponse {
        private final long response;

        public LongResponse(long j) {
            super(null);
            this.response = j;
        }

        public static /* synthetic */ LongResponse copy$default(LongResponse longResponse, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = longResponse.response;
            }
            return longResponse.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getResponse() {
            return this.response;
        }

        @NotNull
        public final LongResponse copy(long response) {
            return new LongResponse(response);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LongResponse) && this.response == ((LongResponse) other).response;
        }

        public final long getResponse() {
            return this.response;
        }

        public int hashCode() {
            return Long.hashCode(this.response);
        }

        @NotNull
        public String toString() {
            return "LongResponse(response=" + this.response + ')';
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse$OtherResponse;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse;", "id", "", "response", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getResponse", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class OtherResponse extends InteractionResponse {

        @Nullable
        private final String id;

        @Nullable
        private final String response;

        public OtherResponse(@Nullable String str, @Nullable String str2) {
            super(null);
            this.id = str;
            this.response = str2;
        }

        public static /* synthetic */ OtherResponse copy$default(OtherResponse otherResponse, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = otherResponse.id;
            }
            if ((i & 2) != 0) {
                str2 = otherResponse.response;
            }
            return otherResponse.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResponse() {
            return this.response;
        }

        @NotNull
        public final OtherResponse copy(@Nullable String id2, @Nullable String response) {
            return new OtherResponse(id2, response);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OtherResponse)) {
                return false;
            }
            OtherResponse otherResponse = (OtherResponse) other;
            return Intrinsics.areEqual(this.id, otherResponse.id) && Intrinsics.areEqual(this.response, otherResponse.response);
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final String getResponse() {
            return this.response;
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.response;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OtherResponse(id=" + this.id + ", response=" + this.response + ')';
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse$StringResponse;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse;", "response", "", "(Ljava/lang/String;)V", "getResponse", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class StringResponse extends InteractionResponse {

        @NotNull
        private final String response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StringResponse(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "response");
            this.response = str;
        }

        public static /* synthetic */ StringResponse copy$default(StringResponse stringResponse, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = stringResponse.response;
            }
            return stringResponse.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getResponse() {
            return this.response;
        }

        @NotNull
        public final StringResponse copy(@NotNull String response) {
            Intrinsics.checkNotNullParameter(response, "response");
            return new StringResponse(response);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StringResponse) && Intrinsics.areEqual(this.response, ((StringResponse) other).response);
        }

        @NotNull
        public final String getResponse() {
            return this.response;
        }

        public int hashCode() {
            return this.response.hashCode();
        }

        @NotNull
        public String toString() {
            return "StringResponse(response=" + this.response + ')';
        }
    }

    public /* synthetic */ InteractionResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private InteractionResponse() {
    }
}
