package com.twilio.twilsock.client;

import com.twilio.util.ErrorInfo;
import com.twilio.voice.EventKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Twilsock.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0093\u0002\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012#\b\u0002\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00040\u0007\u0012#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\u0007\u0012#\b\u0002\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00128\b\u0002\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00040\u0013\u0012#\b\u0002\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00190\u0007¢\u0006\u0002\u0010\u001aR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR5\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00040\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R5\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$RJ\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00040\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R5\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\"\"\u0004\b,\u0010$R5\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00190\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\"\"\u0004\b.\u0010$R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010\u001eR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001c\"\u0004\b2\u0010\u001e¨\u00063"}, d2 = {"Lcom/twilio/twilsock/client/TwilsockObserver;", "", "onConnecting", "Lkotlin/Function0;", "", "onConnected", "onDisconnected", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "reason", "onFatalError", "Lcom/twilio/util/ErrorInfo;", "errorInfo", "onNonFatalError", "onTokenAboutToExpire", "onTokenExpired", "onMessageReceived", "Lkotlin/Function2;", "messageType", "message", "onRawDataReceived", "", EventKeys.DATA, "", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "getOnConnected", "()Lkotlin/jvm/functions/Function0;", "setOnConnected", "(Lkotlin/jvm/functions/Function0;)V", "getOnConnecting", "setOnConnecting", "getOnDisconnected", "()Lkotlin/jvm/functions/Function1;", "setOnDisconnected", "(Lkotlin/jvm/functions/Function1;)V", "getOnFatalError", "setOnFatalError", "getOnMessageReceived", "()Lkotlin/jvm/functions/Function2;", "setOnMessageReceived", "(Lkotlin/jvm/functions/Function2;)V", "getOnNonFatalError", "setOnNonFatalError", "getOnRawDataReceived", "setOnRawDataReceived", "getOnTokenAboutToExpire", "setOnTokenAboutToExpire", "getOnTokenExpired", "setOnTokenExpired", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TwilsockObserver {
    private Function0<Unit> onConnected;
    private Function0<Unit> onConnecting;
    private Function1<? super String, Unit> onDisconnected;
    private Function1<? super ErrorInfo, Unit> onFatalError;
    private Function2<? super String, ? super String, Unit> onMessageReceived;
    private Function1<? super ErrorInfo, Unit> onNonFatalError;
    private Function1<? super byte[], Boolean> onRawDataReceived;
    private Function0<Unit> onTokenAboutToExpire;
    private Function0<Unit> onTokenExpired;

    public TwilsockObserver() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public TwilsockObserver(Function0<Unit> function0, Function0<Unit> function1, Function1<? super String, Unit> function2, Function1<? super ErrorInfo, Unit> function3, Function1<? super ErrorInfo, Unit> function4, Function0<Unit> function5, Function0<Unit> function6, Function2<? super String, ? super String, Unit> function7, Function1<? super byte[], Boolean> function8) {
        Intrinsics.checkNotNullParameter(function0, "onConnecting");
        Intrinsics.checkNotNullParameter(function1, "onConnected");
        Intrinsics.checkNotNullParameter(function2, "onDisconnected");
        Intrinsics.checkNotNullParameter(function3, "onFatalError");
        Intrinsics.checkNotNullParameter(function4, "onNonFatalError");
        Intrinsics.checkNotNullParameter(function5, "onTokenAboutToExpire");
        Intrinsics.checkNotNullParameter(function6, "onTokenExpired");
        Intrinsics.checkNotNullParameter(function7, "onMessageReceived");
        Intrinsics.checkNotNullParameter(function8, "onRawDataReceived");
        this.onConnecting = function0;
        this.onConnected = function1;
        this.onDisconnected = function2;
        this.onFatalError = function3;
        this.onNonFatalError = function4;
        this.onTokenAboutToExpire = function5;
        this.onTokenExpired = function6;
        this.onMessageReceived = function7;
        this.onRawDataReceived = function8;
    }

    public /* synthetic */ TwilsockObserver(Function0 function0, Function0 function1, Function1 function2, Function1 function3, Function1 function4, Function0 function5, Function0 function6, Function2 function7, Function1 function8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function0<Unit>() { // from class: com.twilio.twilsock.client.TwilsockObserver.1
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2316invoke() {
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m2316invoke();
                return Unit.INSTANCE;
            }
        } : function0, (i & 2) != 0 ? new Function0<Unit>() { // from class: com.twilio.twilsock.client.TwilsockObserver.2
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2317invoke() {
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m2317invoke();
                return Unit.INSTANCE;
            }
        } : function1, (i & 4) != 0 ? new Function1<String, Unit>() { // from class: com.twilio.twilsock.client.TwilsockObserver.3
            public final void invoke(String str) {
                Intrinsics.checkNotNullParameter(str, "it");
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.INSTANCE;
            }
        } : function2, (i & 8) != 0 ? new Function1<ErrorInfo, Unit>() { // from class: com.twilio.twilsock.client.TwilsockObserver.4
            public final void invoke(ErrorInfo errorInfo) {
                Intrinsics.checkNotNullParameter(errorInfo, "it");
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ErrorInfo) obj);
                return Unit.INSTANCE;
            }
        } : function3, (i & 16) != 0 ? new Function1<ErrorInfo, Unit>() { // from class: com.twilio.twilsock.client.TwilsockObserver.5
            public final void invoke(ErrorInfo errorInfo) {
                Intrinsics.checkNotNullParameter(errorInfo, "it");
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ErrorInfo) obj);
                return Unit.INSTANCE;
            }
        } : function4, (i & 32) != 0 ? new Function0<Unit>() { // from class: com.twilio.twilsock.client.TwilsockObserver.6
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2318invoke() {
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m2318invoke();
                return Unit.INSTANCE;
            }
        } : function5, (i & 64) != 0 ? new Function0<Unit>() { // from class: com.twilio.twilsock.client.TwilsockObserver.7
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2319invoke() {
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m2319invoke();
                return Unit.INSTANCE;
            }
        } : function6, (i & 128) != 0 ? new Function2<String, String, Unit>() { // from class: com.twilio.twilsock.client.TwilsockObserver.8
            public final void invoke(String str, String str2) {
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(str2, "<anonymous parameter 1>");
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (String) obj2);
                return Unit.INSTANCE;
            }
        } : function7, (i & 256) != 0 ? new Function1<byte[], Boolean>() { // from class: com.twilio.twilsock.client.TwilsockObserver.9
            public final Boolean invoke(byte[] bArr) {
                Intrinsics.checkNotNullParameter(bArr, "it");
                return Boolean.FALSE;
            }
        } : function8);
    }

    public final Function0<Unit> getOnConnecting() {
        return this.onConnecting;
    }

    public final void setOnConnecting(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onConnecting = function0;
    }

    public final Function0<Unit> getOnConnected() {
        return this.onConnected;
    }

    public final void setOnConnected(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onConnected = function0;
    }

    public final Function1<String, Unit> getOnDisconnected() {
        return this.onDisconnected;
    }

    public final void setOnDisconnected(Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onDisconnected = function1;
    }

    public final Function1<ErrorInfo, Unit> getOnFatalError() {
        return this.onFatalError;
    }

    public final void setOnFatalError(Function1<? super ErrorInfo, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onFatalError = function1;
    }

    public final Function1<ErrorInfo, Unit> getOnNonFatalError() {
        return this.onNonFatalError;
    }

    public final void setOnNonFatalError(Function1<? super ErrorInfo, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onNonFatalError = function1;
    }

    public final Function0<Unit> getOnTokenAboutToExpire() {
        return this.onTokenAboutToExpire;
    }

    public final void setOnTokenAboutToExpire(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onTokenAboutToExpire = function0;
    }

    public final Function0<Unit> getOnTokenExpired() {
        return this.onTokenExpired;
    }

    public final void setOnTokenExpired(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onTokenExpired = function0;
    }

    public final Function2<String, String, Unit> getOnMessageReceived() {
        return this.onMessageReceived;
    }

    public final void setOnMessageReceived(Function2<? super String, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.onMessageReceived = function2;
    }

    public final Function1<byte[], Boolean> getOnRawDataReceived() {
        return this.onRawDataReceived;
    }

    public final void setOnRawDataReceived(Function1<? super byte[], Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onRawDataReceived = function1;
    }
}
