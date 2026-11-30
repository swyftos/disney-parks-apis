package com.disney.myaulanimobile_goo;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnetrustConsentHandler.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/myaulanimobile_goo/OnetrustConsentHandler;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onMethodCall", "", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "initializeWithConsent", "clearConsentData", "showPreferenceCenter", "Companion", "app_distributionRelease"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OnetrustConsentHandler implements MethodChannel.MethodCallHandler {
    public static final String CHANNEL_NAME = "disney.flutter.app.onetrust";
    private static final String TAG = "OnetrustConsentHandler";
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static String lastStorageLocation = "";
    private static String lastDomainIdentifier = "";

    public OnetrustConsentHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: compiled from: OnetrustConsentHandler.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/disney/myaulanimobile_goo/OnetrustConsentHandler$Companion;", "", "<init>", "()V", "CHANNEL_NAME", "", "TAG", "lastStorageLocation", "getLastStorageLocation", "()Ljava/lang/String;", "setLastStorageLocation", "(Ljava/lang/String;)V", "lastDomainIdentifier", "getLastDomainIdentifier", "setLastDomainIdentifier", "app_distributionRelease"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getLastStorageLocation() {
            return OnetrustConsentHandler.lastStorageLocation;
        }

        public final void setLastStorageLocation(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            OnetrustConsentHandler.lastStorageLocation = str;
        }

        public final String getLastDomainIdentifier() {
            return OnetrustConsentHandler.lastDomainIdentifier;
        }

        public final void setLastDomainIdentifier(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            OnetrustConsentHandler.lastDomainIdentifier = str;
        }
    }

    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = call.method;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1215799612) {
                if (iHashCode != -344806867) {
                    if (iHashCode == -242583977 && str.equals("clearConsentData")) {
                        clearConsentData(result);
                        return;
                    }
                } else if (str.equals("showPreferenceCenter")) {
                    showPreferenceCenter(call, result);
                    return;
                }
            } else if (str.equals("initializeWithConsent")) {
                initializeWithConsent(call, result);
                return;
            }
        }
        result.notImplemented();
    }

    private final void initializeWithConsent(MethodCall call, final MethodChannel.Result result) {
        String str = (String) call.argument("storageLocation");
        String str2 = str == null ? "" : str;
        String str3 = (String) call.argument("domainIdentifier");
        String str4 = str3 == null ? "" : str3;
        String str5 = (String) call.argument("languageCode");
        if (str5 == null) {
            str5 = "en";
        }
        String str6 = str5;
        String str7 = (String) call.argument("consentToken");
        if (str7 == null) {
            str7 = "";
        }
        String str8 = (String) call.argument("identifier");
        String str9 = str8 != null ? str8 : "";
        String str10 = (String) call.argument("identifierType");
        if (str10 == null) {
            str10 = "IdentityID";
        }
        Log.d(TAG, "Initializing OneTrust with consent sync for identifier: " + str9 + ", type: " + str10);
        lastStorageLocation = str2;
        lastDomainIdentifier = str4;
        OTProfileSyncParams oTProfileSyncParamsBuild = OTProfileSyncParams.OTProfileSyncParamsBuilder.newInstance().setSyncProfile("true").setSyncProfileAuth(str7).setIdentifier(str9).setSyncGroupId(str10).build();
        Intrinsics.checkNotNullExpressionValue(oTProfileSyncParamsBuild, "build(...)");
        OTSdkParams oTSdkParamsBuild = OTSdkParams.SdkParamsBuilder.newInstance().setProfileSyncParams(oTProfileSyncParamsBuild).shouldCreateProfile("true").build();
        Intrinsics.checkNotNullExpressionValue(oTSdkParamsBuild, "build(...)");
        new OTPublishersHeadlessSDK(this.context).startSDK(str2, str4, str6, oTSdkParamsBuild, new OTCallback() { // from class: com.disney.myaulanimobile_goo.OnetrustConsentHandler.initializeWithConsent.1
            @Override // com.onetrust.otpublishers.headless.Public.OTCallback
            public void onSuccess(OTResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                Log.d(OnetrustConsentHandler.TAG, "OneTrust SDK initialized successfully with consent sync");
                result.success(true);
            }

            @Override // com.onetrust.otpublishers.headless.Public.OTCallback
            public void onFailure(OTResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                Log.e(OnetrustConsentHandler.TAG, "OneTrust SDK initialization failed: " + response.getResponseMessage());
                result.success(false);
            }
        });
    }

    private final void clearConsentData(MethodChannel.Result result) {
        Log.d(TAG, "Clearing OneTrust SDK data (logout)");
        new OTPublishersHeadlessSDK(this.context).clearOTSDKData();
        result.success(true);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    private final void showPreferenceCenter(MethodCall call, MethodChannel.Result result) {
        String str;
        Log.d(TAG, "Showing OneTrust Preference Center");
        String str2 = (String) call.argument("domainIdentifier");
        if (str2 == null) {
            str2 = lastDomainIdentifier;
        } else {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = lastDomainIdentifier;
            }
        }
        String str3 = (String) call.argument("storageLocation");
        if (str3 == null) {
            str = lastStorageLocation;
        } else {
            str = str3.length() > 0 ? str3 : null;
            if (str == null) {
                str = lastStorageLocation;
            }
        }
        if (str2.length() == 0) {
            Log.e(TAG, "No domainIdentifier available - cannot show preference center");
            result.success(false);
            return;
        }
        Intent intent = new Intent(this.context, (Class<?>) OnetrustPreferenceCenterActivity.class);
        intent.putExtra("domainIdentifier", str2);
        intent.putExtra("storageLocation", str);
        this.context.startActivity(intent);
        result.success(true);
    }
}
