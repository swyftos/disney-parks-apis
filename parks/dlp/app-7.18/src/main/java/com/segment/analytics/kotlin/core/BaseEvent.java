package com.segment.analytics.kotlin.core;

import com.segment.analytics.kotlin.core.utilities.SegmentInstant;
import com.tagcommander.lib.p000serverside.ETCPaymentMethod;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sovran.kotlin.Store;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 92\u00020\u0001:\u00019B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\r\u0010)\u001a\u00020*H\u0000¢\u0006\u0002\b+J\u001b\u0010,\u001a\u00020*2\u0006\u0010-\u001a\u00020.H\u0080@ø\u0001\u0000¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u0002H2\"\b\b\u0000\u00102*\u00020\u0000¢\u0006\u0002\u00103J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u00107\u001a\u000208H\u0016R\u0018\u0010\u0003\u001a\u00020\u0004X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u00020\nX¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u00060\u0010j\u0002`\u0011X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u00060\u0010j\u0002`\u0017X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u0018\u0010\u001a\u001a\u00020\nX¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\f\"\u0004\b\u001c\u0010\u000eR\u0018\u0010\u001d\u001a\u00020\nX¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u000eR\u0018\u0010 \u001a\u00020!X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0018\u0010&\u001a\u00020\nX¦\u000e¢\u0006\f\u001a\u0004\b'\u0010\f\"\u0004\b(\u0010\u000e\u0082\u0001\u0005:;<=>\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006?"}, d2 = {"Lcom/segment/analytics/kotlin/core/BaseEvent;", "", "()V", "_metadata", "Lcom/segment/analytics/kotlin/core/DestinationMetadata;", "get_metadata", "()Lcom/segment/analytics/kotlin/core/DestinationMetadata;", "set_metadata", "(Lcom/segment/analytics/kotlin/core/DestinationMetadata;)V", "anonymousId", "", "getAnonymousId", "()Ljava/lang/String;", "setAnonymousId", "(Ljava/lang/String;)V", TCEventPropertiesNames.TCE_CONTEXT, "Lkotlinx/serialization/json/JsonObject;", "Lcom/segment/analytics/kotlin/core/AnalyticsContext;", "getContext", "()Lkotlinx/serialization/json/JsonObject;", "setContext", "(Lkotlinx/serialization/json/JsonObject;)V", "integrations", "Lcom/segment/analytics/kotlin/core/Integrations;", "getIntegrations", "setIntegrations", com.google.firebase.messaging.Constants.FirelogAnalytics.PARAM_MESSAGE_ID, "getMessageId", "setMessageId", "timestamp", "getTimestamp", "setTimestamp", "type", "Lcom/segment/analytics/kotlin/core/EventType;", "getType", "()Lcom/segment/analytics/kotlin/core/EventType;", "setType", "(Lcom/segment/analytics/kotlin/core/EventType;)V", "userId", "getUserId", "setUserId", "applyBaseData", "", "applyBaseData$core", "applyBaseEventData", "store", "Lsovran/kotlin/Store;", "applyBaseEventData$core", "(Lsovran/kotlin/Store;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copy", "T", "()Lcom/segment/analytics/kotlin/core/BaseEvent;", "equals", "", ETCPaymentMethod.OTHER, "hashCode", "", "Companion", "Lcom/segment/analytics/kotlin/core/AliasEvent;", "Lcom/segment/analytics/kotlin/core/GroupEvent;", "Lcom/segment/analytics/kotlin/core/IdentifyEvent;", "Lcom/segment/analytics/kotlin/core/ScreenEvent;", "Lcom/segment/analytics/kotlin/core/TrackEvent;", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable(with = BaseEventSerializer.class)
public abstract class BaseEvent {

    @NotNull
    public static final String ALL_INTEGRATIONS_KEY = "All";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    public /* synthetic */ BaseEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String getAnonymousId();

    @NotNull
    public abstract JsonObject getContext();

    @NotNull
    public abstract JsonObject getIntegrations();

    @NotNull
    public abstract String getMessageId();

    @NotNull
    public abstract String getTimestamp();

    @NotNull
    public abstract EventType getType();

    @NotNull
    public abstract String getUserId();

    @NotNull
    public abstract DestinationMetadata get_metadata();

    public abstract void setAnonymousId(@NotNull String str);

    public abstract void setContext(@NotNull JsonObject jsonObject);

    public abstract void setIntegrations(@NotNull JsonObject jsonObject);

    public abstract void setMessageId(@NotNull String str);

    public abstract void setTimestamp(@NotNull String str);

    public abstract void setType(@NotNull EventType eventType);

    public abstract void setUserId(@NotNull String str);

    public abstract void set_metadata(@NotNull DestinationMetadata destinationMetadata);

    private BaseEvent() {
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/segment/analytics/kotlin/core/BaseEvent$Companion;", "", "()V", "ALL_INTEGRATIONS_KEY", "", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/segment/analytics/kotlin/core/BaseEvent;", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final KSerializer<BaseEvent> serializer() {
            return BaseEventSerializer.INSTANCE;
        }
    }

    public final void applyBaseData$core() {
        setTimestamp(SegmentInstant.INSTANCE.now());
        setContext(EventsKt.getEmptyJsonObject());
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        setMessageId(string);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object applyBaseEventData$core(@NotNull Store store, @NotNull Continuation<? super Unit> continuation) {
        BaseEvent$applyBaseEventData$1 baseEvent$applyBaseEventData$1;
        if (continuation instanceof BaseEvent$applyBaseEventData$1) {
            baseEvent$applyBaseEventData$1 = (BaseEvent$applyBaseEventData$1) continuation;
            int i = baseEvent$applyBaseEventData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                baseEvent$applyBaseEventData$1.label = i - Integer.MIN_VALUE;
            } else {
                baseEvent$applyBaseEventData$1 = new BaseEvent$applyBaseEventData$1(this, continuation);
            }
        } else {
            baseEvent$applyBaseEventData$1 = new BaseEvent$applyBaseEventData$1(this, continuation);
        }
        Object objCurrentState = baseEvent$applyBaseEventData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = baseEvent$applyBaseEventData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCurrentState);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserInfo.class);
            baseEvent$applyBaseEventData$1.L$0 = this;
            baseEvent$applyBaseEventData$1.label = 1;
            objCurrentState = store.currentState(orCreateKotlinClass, baseEvent$applyBaseEventData$1);
            if (objCurrentState == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (BaseEvent) baseEvent$applyBaseEventData$1.L$0;
            ResultKt.throwOnFailure(objCurrentState);
        }
        UserInfo userInfo = (UserInfo) objCurrentState;
        if (userInfo == null) {
            return Unit.INSTANCE;
        }
        this.setAnonymousId(userInfo.getAnonymousId());
        this.setIntegrations(EventsKt.getEmptyJsonObject());
        if (StringsKt.isBlank(this.getUserId())) {
            String userId = userInfo.getUserId();
            if (userId == null) {
                userId = "";
            }
            this.setUserId(userId);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final <T extends BaseEvent> T copy() throws NoWhenBranchMatchedException {
        T trackEvent;
        if (this instanceof AliasEvent) {
            trackEvent = new AliasEvent(getUserId(), ((AliasEvent) this).getPreviousId());
        } else if (this instanceof GroupEvent) {
            GroupEvent groupEvent = (GroupEvent) this;
            trackEvent = new GroupEvent(groupEvent.getGroupId(), groupEvent.getTraits());
        } else if (this instanceof IdentifyEvent) {
            trackEvent = new IdentifyEvent(getUserId(), ((IdentifyEvent) this).getTraits());
        } else if (this instanceof ScreenEvent) {
            ScreenEvent screenEvent = (ScreenEvent) this;
            trackEvent = new ScreenEvent(screenEvent.getName(), screenEvent.getCategory(), screenEvent.getProperties());
        } else {
            if (!(this instanceof TrackEvent)) {
                throw new NoWhenBranchMatchedException();
            }
            TrackEvent trackEvent2 = (TrackEvent) this;
            trackEvent = new TrackEvent(trackEvent2.getProperties(), trackEvent2.getEvent());
        }
        trackEvent.setAnonymousId(getAnonymousId());
        trackEvent.setMessageId(getMessageId());
        trackEvent.setTimestamp(getTimestamp());
        trackEvent.setContext(getContext());
        trackEvent.setIntegrations(getIntegrations());
        trackEvent.setUserId(getUserId());
        trackEvent.set_metadata(get_metadata());
        return trackEvent;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.segment.analytics.kotlin.core.BaseEvent");
        BaseEvent baseEvent = (BaseEvent) other;
        return getType() == baseEvent.getType() && Intrinsics.areEqual(getAnonymousId(), baseEvent.getAnonymousId()) && Intrinsics.areEqual(getMessageId(), baseEvent.getMessageId()) && Intrinsics.areEqual(getTimestamp(), baseEvent.getTimestamp()) && Intrinsics.areEqual(getContext(), baseEvent.getContext()) && Intrinsics.areEqual(getIntegrations(), baseEvent.getIntegrations()) && Intrinsics.areEqual(getUserId(), baseEvent.getUserId()) && Intrinsics.areEqual(get_metadata(), baseEvent.get_metadata());
    }

    public int hashCode() {
        return (((((((((((((getType().hashCode() * 31) + getAnonymousId().hashCode()) * 31) + getMessageId().hashCode()) * 31) + getTimestamp().hashCode()) * 31) + getContext().hashCode()) * 31) + getIntegrations().hashCode()) * 31) + getUserId().hashCode()) * 31) + get_metadata().hashCode();
    }
}
