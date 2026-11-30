package com.disney.hkdlprofile.utils;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlprofile.R;
import com.disney.hkdlprofile.model.UserCredential;
import com.disney.id.android.core.migration.IdentityMigrationHandler;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJO\u0010\u0012\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2.\u0010\u0011\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013JG\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042.\u0010\u0011\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016JW\u0010\u0019\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172.\u0010\u0011\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u001c2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001e0\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b!\u0010\"JE\u0010#\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2,\u0010\u0011\u001a(\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\fH\u0007¢\u0006\u0004\b#\u0010$J1\u0010(\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u000f2\u0006\u0010'\u001a\u00020\u000fH\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0006¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b-\u0010\bJA\u00100\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u001d¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b2\u0010\bJ\u0015\u00103\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b3\u0010\bJ\u0015\u00106\u001a\u00020\u00102\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107R\u0014\u00108\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010:\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b:\u00109R\u0014\u0010;\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b;\u00109R\u0014\u0010<\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b<\u00109R\u0014\u0010=\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b=\u00109R\u0014\u0010>\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b>\u00109R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010D¨\u0006F"}, d2 = {"Lcom/disney/hkdlprofile/utils/BiometricUtils;", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "", "getIsBiometricAuthenticated", "(Landroid/content/Context;)Z", "isEncrypt", "Landroidx/fragment/app/r;", "activity", "Lkotlin/Function5;", "", "Ls/f$b;", "", "", "callback", "displayBiometricPrompt", "(ZLandroidx/fragment/app/r;Lkotlin/jvm/functions/Function5;)V", "Ls/f$a;", "getAuthenticationCallback", "(Landroid/content/Context;Lkotlin/jvm/functions/Function5;)Ls/f$a;", "Ls/f;", "biometricPrompt", "promptAuthentication", "(ZLandroid/content/Context;Ls/f;Lkotlin/jvm/functions/Function5;)V", IdentityMigrationHandler.LEGACY_USERNAME_KEY, "Landroidx/appcompat/app/d;", "Lkotlin/Function1;", "Ljava/lang/Void;", "toggleOn", "(Ljava/lang/String;Landroidx/appcompat/app/d;Lkotlin/jvm/functions/Function1;)V", "toggleOff", "(Landroid/content/Context;)V", "readFromBiometric", "(Landroidx/fragment/app/r;Lkotlin/jvm/functions/Function5;)V", "errorCode", "title", "desc", "showMessageBanner", "(Landroidx/fragment/app/r;ILjava/lang/String;Ljava/lang/String;)V", "value", "setIsBiometricAuthenticated", "(Landroid/content/Context;Z)V", "existIsBiometricAuthenticated", "skipBannerPrompt", "password", "storeCredential", "(Landroidx/fragment/app/r;ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "isBiometricChanged", "deviceCanAuthenticate", "Landroidx/fragment/app/Fragment;", "fragment", "setupBiometric", "(Landroidx/fragment/app/Fragment;)V", "TAG", "Ljava/lang/String;", "kSharedPreferences", "kEncryptedData", "kIv", "kBiometricAuthenticatedKey", "secretKeyName", "Lcom/disney/hkdlprofile/utils/CryptographyManager;", "cryptographyManager", "Lcom/disney/hkdlprofile/utils/CryptographyManager;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "mainScope", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nBiometricUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BiometricUtils.kt\ncom/disney/hkdlprofile/utils/BiometricUtils\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,527:1\n48#2,19:528\n84#2,3:547\n*S KotlinDebug\n*F\n+ 1 BiometricUtils.kt\ncom/disney/hkdlprofile/utils/BiometricUtils\n*L\n364#1:528,19\n364#1:547,3\n*E\n"})
public final class BiometricUtils {
    public static final BiometricUtils INSTANCE = new BiometricUtils();
    private static final String TAG = "BiometricUtils";
    private static final String kSharedPreferences = "kSharedPreferences";
    private static final String kEncryptedData = "kEncryptedData";
    private static final String kIv = "kIv";
    private static final String kBiometricAuthenticatedKey = "isBiometricAuthenticated";
    private static final String secretKeyName = "biometricSecretKeyName";
    private static final CryptographyManager cryptographyManager = CryptographyManagerKt.CryptographyManager();
    private static final p0 scope = q0.a(g1.b());
    private static final p0 mainScope = q0.a(g1.c());

    /* JADX INFO: renamed from: com.disney.hkdlprofile.utils.BiometricUtils$readFromBiometric$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlprofile.utils.BiometricUtils$readFromBiometric$1", f = "BiometricUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @Instrumented
    @SourceDebugExtension({"SMAP\nBiometricUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BiometricUtils.kt\ncom/disney/hkdlprofile/utils/BiometricUtils$readFromBiometric$1\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,527:1\n45#2,8:528\n*S KotlinDebug\n*F\n+ 1 BiometricUtils.kt\ncom/disney/hkdlprofile/utils/BiometricUtils$readFromBiometric$1\n*L\n420#1:528,8\n*E\n"})
    static final class C01681 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ androidx.fragment.app.r $activity;
        final /* synthetic */ Function5<Boolean, Integer, s.f.b, String, String, Unit> $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C01681(androidx.fragment.app.r rVar, Function5<? super Boolean, ? super Integer, ? super s.f.b, ? super String, ? super String, Unit> function5, Continuation<? super C01681> continuation) {
            super(2, continuation);
            this.$activity = rVar;
            this.$callback = function5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(androidx.fragment.app.r rVar, Function5 function5, boolean z, int i, s.f.b bVar, String str, String str2) {
            s.f.c cVarB;
            if (z) {
                SharedPreferences sharedPreferences = rVar.getSharedPreferences(BiometricUtils.kSharedPreferences, 0);
                Cipher cipherA = null;
                String string = sharedPreferences.getString(BiometricUtils.kEncryptedData, null);
                if (bVar != null && (cVarB = bVar.b()) != null) {
                    cipherA = cVarB.a();
                }
                if (string == null || cipherA == null) {
                    BiometricUtils.INSTANCE.showMessageBanner(rVar, i, str, str2);
                    function5.invoke(Boolean.FALSE, Integer.valueOf(i), (Object) null, "", "");
                } else {
                    byte[] bArrDecode = Base64.decode(string, 0);
                    try {
                        CryptographyManager cryptographyManager = BiometricUtils.cryptographyManager;
                        Intrinsics.checkNotNull(bArrDecode);
                        UserCredential userCredential = (UserCredential) GsonInstrumentation.fromJson(new Gson(), cryptographyManager.decryptData(bArrDecode, cipherA), UserCredential.class);
                        function5.invoke(Boolean.TRUE, -1, (Object) null, userCredential.getUsername(), userCredential.getPassword());
                    } catch (IOException unused) {
                        Intrinsics.checkNotNull(sharedPreferences);
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.remove(BiometricUtils.kEncryptedData);
                        editorEdit.remove(BiometricUtils.kIv);
                        editorEdit.commit();
                        BiometricUtils.INSTANCE.showMessageBanner(rVar, i, str, str2);
                        function5.invoke(Boolean.FALSE, Integer.valueOf(i), (Object) null, "", "");
                    }
                }
            } else {
                BiometricUtils.INSTANCE.showMessageBanner(rVar, i, str, str2);
                function5.invoke(Boolean.FALSE, Integer.valueOf(i), (Object) null, "", "");
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01681(this.$activity, this.$callback, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BiometricUtils biometricUtils = BiometricUtils.INSTANCE;
            final androidx.fragment.app.r rVar = this.$activity;
            final Function5<Boolean, Integer, s.f.b, String, String, Unit> function5 = this.$callback;
            biometricUtils.displayBiometricPrompt(false, rVar, new Function5() { // from class: com.disney.hkdlprofile.utils.f
                public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                    return BiometricUtils.C01681.invokeSuspend$lambda$0(rVar, function5, ((Boolean) obj2).booleanValue(), ((Integer) obj3).intValue(), (s.f.b) obj4, (String) obj5, (String) obj6);
                }
            });
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlprofile.utils.BiometricUtils$showMessageBanner$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlprofile.utils.BiometricUtils$showMessageBanner$1", f = "BiometricUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01691 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ androidx.fragment.app.r $activity;
        final /* synthetic */ String $desc;
        final /* synthetic */ int $errorCode;
        final /* synthetic */ String $title;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01691(String str, androidx.fragment.app.r rVar, String str2, int i, Continuation<? super C01691> continuation) {
            super(2, continuation);
            this.$desc = str;
            this.$activity = rVar;
            this.$title = str2;
            this.$errorCode = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01691(this.$desc, this.$activity, this.$title, this.$errorCode, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.support.dialog.c.b bVarZ = new com.disney.wdpro.support.dialog.c.b(this.$desc, "tag_test", this.$activity).z(this.$title);
            if (this.$errorCode != 0) {
                bVarZ.d();
            }
            bVarZ.e().show(this.$activity.getSupportFragmentManager(), "tag_test");
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private BiometricUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayBiometricPrompt(boolean isEncrypt, androidx.fragment.app.r activity, Function5<? super Boolean, ? super Integer, ? super s.f.b, ? super String, ? super String, Unit> callback) {
        Executor mainExecutor = androidx.core.content.a.getMainExecutor(activity);
        Intrinsics.checkNotNullExpressionValue(mainExecutor, "getMainExecutor(...)");
        promptAuthentication(isEncrypt, activity, new s.f(activity, mainExecutor, getAuthenticationCallback(activity, callback)), callback);
    }

    private final s.f.a getAuthenticationCallback(final Context context, final Function5<? super Boolean, ? super Integer, ? super s.f.b, ? super String, ? super String, Unit> callback) {
        return new s.f.a() { // from class: com.disney.hkdlprofile.utils.BiometricUtils.getAuthenticationCallback.1
            public void onAuthenticationError(int errorCode, CharSequence errString) {
                Intrinsics.checkNotNullParameter(errString, "errString");
                super.onAuthenticationError(errorCode, errString);
                LogInstrumentation.e(BiometricUtils.TAG, "onAuthenticationError -> " + errorCode);
                callback.invoke(Boolean.FALSE, Integer.valueOf(errorCode), (Object) null, ViewKt.localize(context, "authentication_failed_title"), ViewKt.localize(context, "authentication_failed_unknown_error_try_again_label"));
            }

            public void onAuthenticationSucceeded(s.f.b result) {
                Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
                super.onAuthenticationSucceeded(result);
                callback.invoke(Boolean.TRUE, 0, result, (Object) null, ViewKt.localize(context, "biometric_sign_in_set_up_success"));
            }
        };
    }

    @JvmStatic
    public static final boolean getIsBiometricAuthenticated(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return context.getSharedPreferences(kSharedPreferences, 0).getBoolean(kBiometricAuthenticatedKey, false);
    }

    private final void promptAuthentication(boolean isEncrypt, Context context, s.f biometricPrompt, Function5<? super Boolean, ? super Integer, ? super s.f.b, ? super String, ? super String, Unit> callback) {
        s.f.d dVarA = new s.f.d.a().f(ViewKt.localize(context, isEncrypt ? "biometric_setup_title" : "biometric_login_title")).e(ViewKt.localize(context, isEncrypt ? "biometric_setup_message" : "biometric_login_message")).d(ViewKt.localize(context, "generic_cancel")).a();
        Intrinsics.checkNotNullExpressionValue(dVarA, "build(...)");
        s.e eVarH = s.e.h(context);
        Intrinsics.checkNotNullExpressionValue(eVarH, "from(...)");
        int iB = eVarH.b(15);
        if (iB == 0) {
            if (isEncrypt) {
                biometricPrompt.b(dVarA, new s.f.c(cryptographyManager.getInitializedCipherForEncryption(secretKeyName)));
                return;
            }
            byte[] bArrDecode = Base64.decode(context.getSharedPreferences(kSharedPreferences, 0).getString(kIv, null), 0);
            CryptographyManager cryptographyManager2 = cryptographyManager;
            String str = secretKeyName;
            Intrinsics.checkNotNull(bArrDecode);
            biometricPrompt.b(dVarA, new s.f.c(cryptographyManager2.getInitializedCipherForDecryption(str, bArrDecode)));
            return;
        }
        if (iB == 1) {
            LogInstrumentation.e(TAG, "Biometric features are currently unavailable.");
            callback.invoke(Boolean.FALSE, 1, (Object) null, (Object) null, ViewKt.localize(context, "biometric_unavailable_title"));
        } else if (iB == 11) {
            LogInstrumentation.e(TAG, "Biometric features are not yet enrolled.");
            callback.invoke(Boolean.FALSE, 11, (Object) null, ViewKt.localize(context, "biometric_not_enrolled_title"), ViewKt.localize(context, "biometric_not_enrolled_message"));
        } else if (iB != 12) {
            callback.invoke(Boolean.FALSE, Integer.valueOf(iB), (Object) null, (Object) null, ViewKt.localize(context, "biometric_unavailable_title"));
        } else {
            LogInstrumentation.e(TAG, "No biometric features available on this device.");
            callback.invoke(Boolean.FALSE, 12, (Object) null, (Object) null, ViewKt.localize(context, "biometric_unavailable_title"));
        }
    }

    @JvmStatic
    public static final void readFromBiometric(androidx.fragment.app.r activity, Function5<? super Boolean, ? super Integer, ? super s.f.b, ? super String, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LogInstrumentation.d(TAG, "readFromBiometric START");
        kotlinx.coroutines.i.d(mainScope, (CoroutineContext) null, (r0) null, new C01681(activity, callback, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMessageBanner(androidx.fragment.app.r activity, int errorCode, String title, String desc) {
        if (errorCode == 13) {
            return;
        }
        System.out.println((Object) ("@## BioCode -> " + errorCode + " -> " + title + " -> " + desc));
        if (title != null) {
            kotlinx.coroutines.i.d(mainScope, (CoroutineContext) null, (r0) null, new C01691(desc, activity, title, errorCode, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit storeCredential$lambda$0(String str, String str2, androidx.fragment.app.r rVar, Function1 function1, boolean z, boolean z2, int i, s.f.b bVar, String str3, String str4) {
        s.f.c cVarB;
        Cipher cipherA;
        Intrinsics.checkNotNullParameter(str4, "errorMessage");
        if (z2) {
            if (((bVar == null || (cVarB = bVar.b()) == null || (cipherA = cVarB.a()) == null) ? null : cipherA.getIV()) != null) {
                UserCredential userCredential = new UserCredential(str, str2);
                CryptographyManager cryptographyManager2 = cryptographyManager;
                String json = GsonInstrumentation.toJson(new Gson(), userCredential);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                s.f.c cVarB2 = bVar.b();
                Cipher cipherA2 = cVarB2 != null ? cVarB2.a() : null;
                Intrinsics.checkNotNull(cipherA2);
                EncryptedData encryptedDataEncryptData = cryptographyManager2.encryptData(json, cipherA2);
                rVar.getSharedPreferences(kSharedPreferences, 0).edit().putString(kEncryptedData, Base64.encodeToString(encryptedDataEncryptData.getCiphertext(), 0)).putString(kIv, Base64.encodeToString(encryptedDataEncryptData.getInitializationVector(), 0)).apply();
                INSTANCE.setIsBiometricAuthenticated(rVar, true);
                function1.invoke(Boolean.TRUE);
            } else {
                INSTANCE.setIsBiometricAuthenticated(rVar, false);
                function1.invoke(Boolean.FALSE);
            }
        } else {
            INSTANCE.setIsBiometricAuthenticated(rVar, false);
            function1.invoke(Boolean.FALSE);
        }
        boolean zContains = CollectionsKt.listOf(new Integer[]{11, 0, 7}).contains(Integer.valueOf(i));
        if (!z && zContains) {
            INSTANCE.showMessageBanner(rVar, i, str3, str4);
        }
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final void toggleOff(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        context.getSharedPreferences(kSharedPreferences, 0).edit().remove(kEncryptedData).remove(kIv).apply();
        INSTANCE.setIsBiometricAuthenticated(context, false);
    }

    @JvmStatic
    public static final void toggleOn(final String username, final androidx.appcompat.app.d activity, final Function1<? super Boolean, Void> callback) {
        Intrinsics.checkNotNullParameter(username, IdentityMigrationHandler.LEGACY_USERNAME_KEY);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final EditText editText = new EditText(activity);
        editText.setInputType(129);
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(activity, R.style.TWDCAlertDialogTheme).setMessage(ViewKt.localize(activity, "biometric_sign_in_enter_your_password_alert_content")).setTitle(ViewKt.localize(activity, "biometric_sign_in_enter_your_password_alert_title")).setView(editText).setPositiveButton(ViewKt.localize(activity, "generic_confirm"), new DialogInterface.OnClickListener() { // from class: com.disney.hkdlprofile.utils.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                BiometricUtils.toggleOn$lambda$0(activity, username, editText, callback, dialogInterface, i);
            }
        }).setNeutralButton(ViewKt.localize(activity, "generic_cancel"), new DialogInterface.OnClickListener() { // from class: com.disney.hkdlprofile.utils.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                BiometricUtils.toggleOn$lambda$1(activity, callback, dialogInterface, i);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.hkdlprofile.utils.c
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                BiometricUtils.toggleOn$lambda$2(activity, callback, dialogInterface);
            }
        }).create();
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.disney.hkdlprofile.utils.d
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                BiometricUtils.toggleOn$lambda$3(alertDialogCreate, dialogInterface);
            }
        });
        editText.addTextChangedListener(new TextWatcher() { // from class: com.disney.hkdlprofile.utils.BiometricUtils$toggleOn$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                if (String.valueOf(s).length() > 0) {
                    alertDialogCreate.getButton(-1).setEnabled(true);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toggleOn$lambda$0(androidx.appcompat.app.d dVar, String str, EditText editText, Function1 function1, DialogInterface dialogInterface, int i) {
        kotlinx.coroutines.i.d(scope, (CoroutineContext) null, (r0) null, new BiometricUtils$toggleOn$dialog$1$1(dVar, str, editText, function1, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toggleOn$lambda$1(androidx.appcompat.app.d dVar, Function1 function1, DialogInterface dialogInterface, int i) {
        INSTANCE.setIsBiometricAuthenticated(dVar, false);
        function1.invoke(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toggleOn$lambda$2(androidx.appcompat.app.d dVar, Function1 function1, DialogInterface dialogInterface) {
        INSTANCE.setIsBiometricAuthenticated(dVar, false);
        function1.invoke(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toggleOn$lambda$3(AlertDialog alertDialog, DialogInterface dialogInterface) {
        alertDialog.getButton(-1).setEnabled(false);
    }

    public final boolean deviceCanAuthenticate(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        s.e eVarH = s.e.h(context);
        Intrinsics.checkNotNullExpressionValue(eVarH, "from(...)");
        return eVarH.b(15) == 0;
    }

    public final boolean existIsBiometricAuthenticated(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return context.getSharedPreferences(kSharedPreferences, 0).contains(kBiometricAuthenticatedKey);
    }

    public final boolean isBiometricChanged(Context context) throws Exception {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        try {
            byte[] bArrDecode = Base64.decode(context.getSharedPreferences(kSharedPreferences, 0).getString(kIv, null), 0);
            CryptographyManager cryptographyManager2 = cryptographyManager;
            String str = secretKeyName;
            Intrinsics.checkNotNull(bArrDecode);
            cryptographyManager2.getInitializedCipherForDecryption(str, bArrDecode);
            return false;
        } catch (Exception e) {
            if ((e instanceof InvalidKeyException) || (e instanceof KeyPermanentlyInvalidatedException)) {
                return true;
            }
            throw e;
        }
    }

    public final void setIsBiometricAuthenticated(Context context, boolean value) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        context.getSharedPreferences(kSharedPreferences, 0).edit().putBoolean(kBiometricAuthenticatedKey, value).apply();
    }

    public final void setupBiometric(Fragment fragment) {
        Intent intent;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (Build.VERSION.SDK_INT >= 30) {
            intent = new Intent("android.settings.BIOMETRIC_ENROLL");
            intent.putExtra("android.provider.extra.BIOMETRIC_AUTHENTICATORS_ALLOWED", 15);
        } else {
            intent = new Intent("android.settings.FINGERPRINT_ENROLL");
        }
        fragment.startActivityForResult(intent, 123);
    }

    public final void storeCredential(final androidx.fragment.app.r activity, final boolean skipBannerPrompt, final String username, final String password, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(username, IdentityMigrationHandler.LEGACY_USERNAME_KEY);
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(callback, "callback");
        displayBiometricPrompt(true, activity, new Function5() { // from class: com.disney.hkdlprofile.utils.e
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return BiometricUtils.storeCredential$lambda$0(username, password, activity, callback, skipBannerPrompt, ((Boolean) obj).booleanValue(), ((Integer) obj2).intValue(), (s.f.b) obj3, (String) obj4, (String) obj5);
            }
        });
    }
}
