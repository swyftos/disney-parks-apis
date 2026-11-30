package com.disney.wdpro.service.model.itinerary;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.service.dto.FriendDTO;
import com.disney.wdpro.service.model.fnf.AccessClassificationType;
import com.disney.wdpro.service.model.fnf.GroupClassificationType;
import com.disney.wdpro.service.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aBU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0017\u001a\u00020\u0018R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u001b\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend;", "", "accessClassificationCode", "", "errors", "Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend$ErrorResponse;", "groupClassificationCode", "profileId", "relationshipClassification", "shareClassificationCode", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend$ErrorResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V", "getAccessClassificationCode", "()Ljava/lang/String;", "getErrors", "()Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend$ErrorResponse;", "getGroupClassificationCode", "getProfileId", "getRelationshipClassification", "getShareClassificationCode", "()[Ljava/lang/String;", "[Ljava/lang/String;", "isOwned", "", "ErrorResponse", "Companion", "booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ItineraryFriend {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String accessClassificationCode;

    @Nullable
    private final ErrorResponse errors;

    @Nullable
    private final String groupClassificationCode;

    @Nullable
    private final String profileId;

    @Nullable
    private final String relationshipClassification;

    @Nullable
    private final String[] shareClassificationCode;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend$Companion;", "", "<init>", "()V", "fromFriendDTO", "Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend;", "friendDTO", "Lcom/disney/wdpro/service/dto/FriendDTO;", "booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final ItineraryFriend fromFriendDTO(@Nullable FriendDTO friendDTO) {
            if (friendDTO == null) {
                return new ItineraryFriend(null, null, null, null, null, null, 63, null);
            }
            AccessClassificationType accessClassificationCode = friendDTO.getAccessClassificationCode();
            String string = accessClassificationCode != null ? accessClassificationCode.toString() : null;
            GroupClassificationType groupClassificationCode = friendDTO.getGroupClassificationCode();
            return new ItineraryFriend(string, null, groupClassificationCode != null ? groupClassificationCode.toString() : null, friendDTO.getProfileId(), friendDTO.getRelationshipClassification(), friendDTO.getShareClassificationCode());
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend$ErrorResponse;", "", "<init>", "()V", "errors", "", "Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend$ErrorResponse$Errors;", "getErrors", "()[Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend$ErrorResponse$Errors;", "[Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend$ErrorResponse$Errors;", "Errors", "booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ErrorResponse {

        @Nullable
        private final Errors[] errors;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u0010B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend$ErrorResponse$Errors;", "", "typeId", "", CBSpecialEventsConstants.MESSAGE, "field", "stackTrace", "Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend$ErrorResponse$Errors$StackTrace;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend$ErrorResponse$Errors$StackTrace;)V", "getTypeId", "()Ljava/lang/String;", "getMessage", "getField", "getStackTrace", "()Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend$ErrorResponse$Errors$StackTrace;", "StackTrace", "booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Errors {

            @Nullable
            private final String field;

            @Nullable
            private final String message;

            @Nullable
            private final StackTrace stackTrace;

            @Nullable
            private final String typeId;

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend$ErrorResponse$Errors$StackTrace;", "", "className", "", "fileName", "methodName", "lineNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClassName", "()Ljava/lang/String;", "getFileName", "getMethodName", "getLineNumber", "booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class StackTrace {

                @Nullable
                private final String className;

                @Nullable
                private final String fileName;

                @Nullable
                private final String lineNumber;

                @Nullable
                private final String methodName;

                public StackTrace() {
                    this(null, null, null, null, 15, null);
                }

                @Nullable
                public final String getClassName() {
                    return this.className;
                }

                @Nullable
                public final String getFileName() {
                    return this.fileName;
                }

                @Nullable
                public final String getLineNumber() {
                    return this.lineNumber;
                }

                @Nullable
                public final String getMethodName() {
                    return this.methodName;
                }

                public StackTrace(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                    this.className = str;
                    this.fileName = str2;
                    this.methodName = str3;
                    this.lineNumber = str4;
                }

                public /* synthetic */ StackTrace(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
                }
            }

            public Errors() {
                this(null, null, null, null, 15, null);
            }

            @Nullable
            public final String getField() {
                return this.field;
            }

            @Nullable
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            public final StackTrace getStackTrace() {
                return this.stackTrace;
            }

            @Nullable
            public final String getTypeId() {
                return this.typeId;
            }

            public Errors(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable StackTrace stackTrace) {
                this.typeId = str;
                this.message = str2;
                this.field = str3;
                this.stackTrace = stackTrace;
            }

            public /* synthetic */ Errors(String str, String str2, String str3, StackTrace stackTrace, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : stackTrace);
            }
        }

        @Nullable
        public final Errors[] getErrors() {
            return this.errors;
        }
    }

    public ItineraryFriend() {
        this(null, null, null, null, null, null, 63, null);
    }

    @JvmStatic
    @NotNull
    public static final ItineraryFriend fromFriendDTO(@Nullable FriendDTO friendDTO) {
        return INSTANCE.fromFriendDTO(friendDTO);
    }

    @Nullable
    public final String getAccessClassificationCode() {
        return this.accessClassificationCode;
    }

    @Nullable
    public final ErrorResponse getErrors() {
        return this.errors;
    }

    @Nullable
    public final String getGroupClassificationCode() {
        return this.groupClassificationCode;
    }

    @Nullable
    public final String getProfileId() {
        return this.profileId;
    }

    @Nullable
    public final String getRelationshipClassification() {
        return this.relationshipClassification;
    }

    @Nullable
    public final String[] getShareClassificationCode() {
        return this.shareClassificationCode;
    }

    public final boolean isOwned() {
        String str = this.relationshipClassification;
        return str != null && StringsKt.equals(str, Constants.OWNED, true);
    }

    public ItineraryFriend(@Nullable String str, @Nullable ErrorResponse errorResponse, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String[] strArr) {
        this.accessClassificationCode = str;
        this.errors = errorResponse;
        this.groupClassificationCode = str2;
        this.profileId = str3;
        this.relationshipClassification = str4;
        this.shareClassificationCode = strArr;
    }

    public /* synthetic */ ItineraryFriend(String str, ErrorResponse errorResponse, String str2, String str3, String str4, String[] strArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : errorResponse, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : strArr);
    }
}
