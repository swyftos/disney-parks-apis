package com.disney.hkdlcore.views.selfie;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.databinding.SelfieActivityBinding;
import com.disney.hkdlcore.extensions.ContextExtKt;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseActivity;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdluilib.view.scanner.CameraSelfieState;
import com.disney.hkdluilib.view.selfie.SelfieView;
import java.io.ByteArrayOutputStream;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0013\u0010\u0004J\u0013\u0010\u0014\u001a\u00020\u0005*\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0016\u0010\u0004J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/disney/hkdlcore/views/selfie/SelfieActivity;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseActivity;", "Lcom/disney/hkdlcore/databinding/SelfieActivityBinding;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "onClickCloseButton", C4Constants.LogDomain.DEFAULT, "imageBase64", "onClickConfirmButton", "(Ljava/lang/String;)V", "setSelfieViewPermissionDeniedState", "setSelfieViewDisabledState", "requestCameraPermission", "startSelfieCamera", "Landroid/graphics/Bitmap;", "bitmap", "bitmapToBase64", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "onBackPressed", "onViewCreated", "(Lcom/disney/hkdlcore/databinding/SelfieActivityBinding;)V", "onResume", "Landroid/view/LayoutInflater;", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Lcom/disney/hkdlcore/databinding/SelfieActivityBinding;", "Lg/b;", "cameraPermissionLauncher", "Lg/b;", C4Constants.LogDomain.DEFAULT, "isLaunchedCamera", "Z", "Companion", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSelfieActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelfieActivity.kt\ncom/disney/hkdlcore/views/selfie/SelfieActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,200:1\n257#2,2:201\n*S KotlinDebug\n*F\n+ 1 SelfieActivity.kt\ncom/disney/hkdlcore/views/selfie/SelfieActivity\n*L\n113#1:201,2\n*E\n"})
public final class SelfieActivity extends HKDLBaseActivity<SelfieActivityBinding> {
    public static final String IMAGE = "IMAGE";
    public static final int SELFIE_RESULT_CODE_ON_CLICK_CLOSE_BUTTON = 10001;
    public static final int SELFIE_RESULT_CODE_ON_CLICK_CONFIRM_BUTTON = 10002;
    private final g.b<String> cameraPermissionLauncher = registerForActivityResult(new h.h(), new g.a() { // from class: com.disney.hkdlcore.views.selfie.k
        public final void a(Object obj) {
            SelfieActivity.cameraPermissionLauncher$lambda$0(this.a, ((Boolean) obj).booleanValue());
        }
    });
    private boolean isLaunchedCamera;
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public final String bitmapToBase64(Bitmap bitmap) {
        float f = 1024;
        float fMin = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
        Bitmap bitmapCreateScaledBitmap = fMin < 1.0f ? Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), true) : bitmap;
        Intrinsics.checkNotNull(bitmapCreateScaledBitmap);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 60, byteArrayOutputStream);
        if (!Intrinsics.areEqual(bitmapCreateScaledBitmap, bitmap)) {
            bitmapCreateScaledBitmap.recycle();
        }
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cameraPermissionLauncher$lambda$0(SelfieActivity selfieActivity, boolean z) {
        if (z) {
            selfieActivity.startSelfieCamera();
        } else {
            selfieActivity.setSelfieViewPermissionDeniedState();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClickCloseButton() {
        setResult(10001);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onClickConfirmButton(String imageBase64) {
        Intent intent = new Intent();
        intent.putExtra(IMAGE, imageBase64);
        setResult(10002, intent);
        finish();
    }

    private final void requestCameraPermission() {
        this.cameraPermissionLauncher.a("android.permission.CAMERA");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setSelfieViewDisabledState() {
        SelfieView selfieView = ((SelfieActivityBinding) getBinding()).selfieView;
        Context baseContext = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        CameraSelfieState.Disabled disabled = new CameraSelfieState.Disabled(ViewKt.localize(baseContext, "page.paragraph.camera_not_working.text"));
        Function1 function1 = new Function1() { // from class: com.disney.hkdlcore.views.selfie.e
            public final Object invoke(Object obj) {
                return SelfieActivity.setSelfieViewDisabledState$lambda$0((Bitmap) obj);
            }
        };
        Function1 function2 = new Function1() { // from class: com.disney.hkdlcore.views.selfie.f
            public final Object invoke(Object obj) {
                return SelfieActivity.setSelfieViewDisabledState$lambda$1((String) obj);
            }
        };
        Function0 function0 = new Function0() { // from class: com.disney.hkdlcore.views.selfie.g
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        selfieView.bind(disabled, function1, function2, function0, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setSelfieViewDisabledState$lambda$0(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "it");
        return C4Constants.LogDomain.DEFAULT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setSelfieViewDisabledState$lambda$1(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setSelfieViewPermissionDeniedState() {
        SelfieView selfieView = ((SelfieActivityBinding) getBinding()).selfieView;
        Context baseContext = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        String strLocalize = ViewKt.localize(baseContext, "page.paragraph.camera_access_denied.text");
        Context baseContext2 = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext2, "getBaseContext(...)");
        CameraSelfieState.PermissionDenied permissionDenied = new CameraSelfieState.PermissionDenied(strLocalize, ViewKt.localize(baseContext2, "page.btn.go_to_setting.text"));
        Function1 function1 = new Function1() { // from class: com.disney.hkdlcore.views.selfie.h
            public final Object invoke(Object obj) {
                return SelfieActivity.setSelfieViewPermissionDeniedState$lambda$0((Bitmap) obj);
            }
        };
        Function1 function2 = new Function1() { // from class: com.disney.hkdlcore.views.selfie.i
            public final Object invoke(Object obj) {
                return SelfieActivity.setSelfieViewPermissionDeniedState$lambda$1((String) obj);
            }
        };
        Function0 function0 = new Function0() { // from class: com.disney.hkdlcore.views.selfie.j
            public final Object invoke() {
                return SelfieActivity.setSelfieViewPermissionDeniedState$lambda$2(this.a);
            }
        };
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        selfieView.bind(permissionDenied, function1, function2, function0, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setSelfieViewPermissionDeniedState$lambda$0(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "it");
        return C4Constants.LogDomain.DEFAULT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setSelfieViewPermissionDeniedState$lambda$1(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit setSelfieViewPermissionDeniedState$lambda$2(SelfieActivity selfieActivity) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", selfieActivity.getPackageName(), null));
        selfieActivity.startActivity(intent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void startSelfieCamera() {
        if (androidx.core.content.a.checkSelfPermission(((SelfieActivityBinding) getBinding()).getRoot().getContext(), "android.permission.CAMERA") == 0 && ContextExtKt.isDeviceHasCamera(this) && !this.isLaunchedCamera) {
            this.isLaunchedCamera = true;
            SelfieView selfieView = ((SelfieActivityBinding) getBinding()).selfieView;
            Context baseContext = getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            String strLocalize = ViewKt.localize(baseContext, "camera.label.tips.text");
            Context baseContext2 = getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext2, "getBaseContext(...)");
            String strLocalize2 = ViewKt.localize(baseContext2, "page.btn.retake.text");
            Context baseContext3 = getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext3, "getBaseContext(...)");
            String strLocalize3 = ViewKt.localize(baseContext3, "page.btn.confirm.text");
            Context baseContext4 = getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext4, "getBaseContext(...)");
            CameraSelfieState.AvailableToUseCamera availableToUseCamera = new CameraSelfieState.AvailableToUseCamera(strLocalize, strLocalize2, strLocalize3, ViewKt.localize(baseContext4, "camera.label.tips_preview.text"));
            Function1 function1 = new Function1() { // from class: com.disney.hkdlcore.views.selfie.a
                public final Object invoke(Object obj) {
                    return SelfieActivity.startSelfieCamera$lambda$0(this.a, (Bitmap) obj);
                }
            };
            Function1 function2 = new Function1() { // from class: com.disney.hkdlcore.views.selfie.c
                public final Object invoke(Object obj) {
                    return SelfieActivity.startSelfieCamera$lambda$1(this.a, (String) obj);
                }
            };
            Function0 function0 = new Function0() { // from class: com.disney.hkdlcore.views.selfie.d
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            selfieView.bind(availableToUseCamera, function1, function2, function0, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String startSelfieCamera$lambda$0(SelfieActivity selfieActivity, Bitmap bitmap) {
        Object obj;
        Intrinsics.checkNotNullParameter(bitmap, "it");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl((String) kotlinx.coroutines.i.e(g1.b(), new SelfieActivity$startSelfieCamera$1$1$1(selfieActivity, bitmap, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        String str = (String) (Result.isFailure-impl(obj) ? null : obj);
        return str == null ? C4Constants.LogDomain.DEFAULT : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startSelfieCamera$lambda$1(SelfieActivity selfieActivity, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        selfieActivity.onClickConfirmButton(str);
        return Unit.INSTANCE;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        onClickCloseButton();
    }

    protected void onResume() {
        super.onResume();
        startSelfieCamera();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public SelfieActivityBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        SelfieActivityBinding selfieActivityBindingInflate = SelfieActivityBinding.inflate(LayoutInflater.from(this));
        Intrinsics.checkNotNullExpressionValue(selfieActivityBindingInflate, "inflate(...)");
        return selfieActivityBindingInflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.hkdlcore.views.bases.HKDLBaseActivity
    public void onViewCreated(SelfieActivityBinding selfieActivityBinding) {
        Intrinsics.checkNotNullParameter(selfieActivityBinding, "<this>");
        if (ContextExtKt.isDeviceHasCamera(this)) {
            requestCameraPermission();
        } else {
            setSelfieViewDisabledState();
        }
        HKDLToolbar hKDLToolbar = ((SelfieActivityBinding) getBinding()).toolbar;
        Context baseContext = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        hKDLToolbar.setNavbarType(new NavbarType.Close(ViewKt.localize(baseContext, "camera.title.camera.text"), null, 2, null));
        int color = androidx.core.content.a.getColor(selfieActivityBinding.getRoot().getContext(), R.color.white);
        hKDLToolbar.getBinding().toolbarIconLeft.setImageTintList(ColorStateList.valueOf(color));
        hKDLToolbar.getBinding().toolbarIconLeft.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlcore.views.selfie.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.onClickCloseButton();
            }
        });
        hKDLToolbar.getBinding().toolbarTitle.setTextColor(color);
        View view = hKDLToolbar.getBinding().separator;
        Intrinsics.checkNotNullExpressionValue(view, "separator");
        view.setVisibility(8);
    }
}
