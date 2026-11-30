package com.disney.flutter.oneid_flutter.common;

import android.util.Log;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.flutter.oneid_flutter.model.EventResult;
import com.disney.flutter.oneid_flutter.model.EventType;
import com.disney.id.android.Guest;
import com.disney.id.android.GuestCallbackData;
import com.disney.id.android.OneID;
import com.disney.id.android.OneIDCallback;
import com.disney.id.android.OneIDError;
import com.disney.id.android.Profile;
import com.disney.id.android.Token;
import com.disney.id.android.TokenCallbackData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuestCallBackDelegate.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0006*\u0001\u0015\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BY\u0012\u001a\u0010\u0003\u001a\u0016\u0012\f\u0012\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0002H\u0016J\u0010\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0002H\u0016R\"\u0010\u0003\u001a\u0016\u0012\f\u0012\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0002X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/disney/flutter/oneid_flutter/common/GuestCallBackDelegate;", "Lcom/disney/id/android/OneIDCallback;", "Lcom/disney/id/android/GuestCallbackData;", "onError", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "callback", "Lcom/disney/flutter/oneid_flutter/model/EventResult;", "highTrustExpiration", "", "serverUpdate", "", "retryGetSession", "Lkotlin/Function0;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/Long;ZLkotlin/jvm/functions/Function0;)V", "Ljava/lang/Long;", "guestData", "tokenCallback", "com/disney/flutter/oneid_flutter/common/GuestCallBackDelegate$tokenCallback$1", "Lcom/disney/flutter/oneid_flutter/common/GuestCallBackDelegate$tokenCallback$1;", "onSuccess", Guest.DATA, "onFailure", "oneid_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class GuestCallBackDelegate implements OneIDCallback<GuestCallbackData> {
    private final Function1<EventResult, Unit> callback;
    private GuestCallbackData guestData;
    private Long highTrustExpiration;
    private final Function1<Exception, Unit> onError;
    private final Function0<Unit> retryGetSession;
    private boolean serverUpdate;
    private final GuestCallBackDelegate$tokenCallback$1 tokenCallback;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.disney.flutter.oneid_flutter.common.GuestCallBackDelegate$tokenCallback$1] */
    public GuestCallBackDelegate(Function1<? super Exception, Unit> function1, Function1<? super EventResult, Unit> function2, Long l, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function1, "onError");
        Intrinsics.checkNotNullParameter(function2, "callback");
        Intrinsics.checkNotNullParameter(function0, "retryGetSession");
        this.onError = function1;
        this.callback = function2;
        this.highTrustExpiration = l;
        this.serverUpdate = z;
        this.retryGetSession = function0;
        this.tokenCallback = new OneIDCallback<TokenCallbackData>() { // from class: com.disney.flutter.oneid_flutter.common.GuestCallBackDelegate$tokenCallback$1
            @Override // com.disney.id.android.OneIDCallback
            public void onFailure(TokenCallbackData data) {
                String code;
                Intrinsics.checkNotNullParameter(data, Guest.DATA);
                Log.d(ConstantsKt.ONE_ID_TAG, "onFailure token");
                OneIDError error = data.getError();
                if (error == null || (code = error.getCode()) == null || !code.equals("NO_CONNECTION")) {
                    Function1 function3 = this.this$0.onError;
                    OneIDError error2 = data.getError();
                    function3.invoke(new Exception(String.valueOf(error2 != null ? error2.getMessage() : null)));
                    return;
                }
                this.this$0.retryGetSession.invoke();
            }

            @Override // com.disney.id.android.OneIDCallback
            public void onSuccess(TokenCallbackData data) {
                Profile profile;
                Intrinsics.checkNotNullParameter(data, Guest.DATA);
                Log.d(ConstantsKt.ONE_ID_TAG, "onSuccess Token");
                GuestCallBackDelegate guestCallBackDelegate = this.this$0;
                Token token = data.getToken();
                guestCallBackDelegate.highTrustExpiration = token != null ? token.getHighTrustTTL() : null;
                EventType eventType = EventType.Login;
                GuestCallbackData guestCallbackData = this.this$0.guestData;
                if (guestCallbackData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guestData");
                    guestCallbackData = null;
                }
                Guest guest = guestCallbackData.getGuest();
                Map<?, ?> map = (guest == null || (profile = guest.getProfile()) == null) ? null : ExtensionsKt.toMap(profile);
                Token token2 = data.getToken();
                EventResult eventResult = new EventResult(eventType, map, token2 != null ? ExtensionsKt.toMap(token2) : null);
                System.out.print((Object) "print");
                this.this$0.callback.invoke(eventResult);
            }
        };
    }

    public /* synthetic */ GuestCallBackDelegate(Function1 function1, Function1 function2, Long l, boolean z, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function2, l, (i & 8) != 0 ? true : z, function0);
    }

    @Override // com.disney.id.android.OneIDCallback
    public void onSuccess(GuestCallbackData data) {
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        this.guestData = data;
        Log.d(ConstantsKt.ONE_ID_TAG, "onSuccess data");
        OneID.getToken$default(OneID.INSTANCE.shared(), this.tokenCallback, null, this.serverUpdate, 2, null);
    }

    @Override // com.disney.id.android.OneIDCallback
    public void onFailure(GuestCallbackData data) {
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        Log.d(ConstantsKt.ONE_ID_TAG, "onFailure data");
        Function1<Exception, Unit> function1 = this.onError;
        OneIDError error = data.getError();
        function1.invoke(new Exception(String.valueOf(error != null ? error.getMessage() : null)));
    }
}
