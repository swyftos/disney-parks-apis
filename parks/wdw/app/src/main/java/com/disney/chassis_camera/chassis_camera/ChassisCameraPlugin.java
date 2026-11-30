package com.disney.chassis_camera.chassis_camera;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.chassis_camera.chassis_camera.ChassisCameraPlugin;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xd0.b;
import xd0.c;
import yd0.a;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0016J0\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0016H\u0002J\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u0016H\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\u001fH\u0002J\u0018\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u001aH\u0002J\u0012\u0010%\u001a\u00020\n2\b\b\u0001\u0010&\u001a\u00020\fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/chassis_camera/chassis_camera/ChassisCameraPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "channel", "Lio/flutter/plugin/common/MethodChannel;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "onAttachedToEngine", C4Constants.LogDomain.DEFAULT, "flutterPluginBinding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onMethodCall", "call", "Lio/flutter/plugin/common/MethodCall;", UXProxyConstants.Telemetry.RESULT_KEY, "Lio/flutter/plugin/common/MethodChannel$Result;", "scanImageForBarcode", "imageBytes", C4Constants.LogDomain.DEFAULT, "width", C4Constants.LogDomain.DEFAULT, "height", "rotation", "getBarcodeTypeName", C4Constants.LogDomain.DEFAULT, "type", "getBarcodeFormatName", "format", "isTorchOn", C4Constants.LogDomain.DEFAULT, "setTorch", "torchOn", "saveToLocalPhotos", "imagePath", "imageName", "onDetachedFromEngine", "binding", "chassis_camera_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SuppressLint({"InlinedApi"})
@SourceDebugExtension({"SMAP\nChassisCameraPlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChassisCameraPlugin.kt\ncom/disney/chassis_camera/chassis_camera/ChassisCameraPlugin\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"})
public final class ChassisCameraPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private MethodChannel channel;
    private Context context;

    private final String getBarcodeFormatName(int format) {
        if (format == 1) {
            return "code128";
        }
        if (format == 2) {
            return "code39";
        }
        switch (format) {
            case 4:
                return "code93";
            case 8:
                return "codabar";
            case 16:
                return "dataMatrix";
            case 32:
                return "ean13";
            case 64:
                return "ean8";
            case 128:
                return "itf";
            case CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS /* 256 */:
                return "qrCode";
            case 512:
                return "upcA";
            case 1024:
                return "upcE";
            case 2048:
                return "pdf417";
            case C4Constants.DocumentFlags.EXISTS /* 4096 */:
                return "aztec";
            default:
                return "all";
        }
    }

    private final String getBarcodeTypeName(int type) {
        switch (type) {
            case 1:
                return "contactInfo";
            case 2:
                return SensitiveDataObfuscator.SharedKeys.EMAIL;
            case 3:
                return "isbn";
            case 4:
                return "phone";
            case 5:
                return "product";
            case 6:
                return "sms";
            case 7:
                return "text";
            case 8:
                return "url";
            case 9:
                return "wifi";
            case 10:
                return "geo";
            case 11:
                return "calendarEvent";
            case 12:
                return "driverLicense";
            default:
                return UXProxyConstants.Telemetry.UNKNOWN_VALUE;
        }
    }

    private final boolean isTorchOn() throws CameraAccessException {
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            context = null;
        }
        Object systemService = context.getSystemService("camera");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        CameraManager cameraManager = (CameraManager) systemService;
        CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(cameraManager.getCameraIdList()[0]);
        Intrinsics.checkNotNullExpressionValue(cameraCharacteristics, "getCameraCharacteristics(...)");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$0(MethodChannel.Result result, a aVar) {
        result.success(aVar.c());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMethodCall$lambda$3(MethodChannel.Result result, Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "e");
        result.error("BarcodeError", exc.toString(), (Object) null);
    }

    private final void saveToLocalPhotos(String imagePath, String imageName) {
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            context = null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", imageName);
        contentValues.put("mime_type", "image/jpg");
        contentValues.put("relative_path", Environment.DIRECTORY_DCIM);
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(imagePath));
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
            if (outputStreamOpenOutputStream == null) {
                return;
            }
            byte[] bArr = new byte[8192];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    fileInputStream.close();
                    outputStreamOpenOutputStream.close();
                    return;
                }
                outputStreamOpenOutputStream.write(bArr, 0, i);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private final void scanImageForBarcode(byte[] imageBytes, int width, int height, int rotation, final MethodChannel.Result result) {
        try {
            de0.a aVarA = de0.a.a(imageBytes, width, height, rotation, 17);
            Intrinsics.checkNotNullExpressionValue(aVarA, "fromByteArray(...)");
            b bVarA = new b.a().b(0, new int[0]).a();
            Intrinsics.checkNotNullExpressionValue(bVarA, "build(...)");
            xd0.a aVarA2 = c.a(bVarA);
            Intrinsics.checkNotNullExpressionValue(aVarA2, "getClient(...)");
            Task taskA0 = aVarA2.a0(aVarA);
            final Function1 function1 = new Function1() { // from class: ik.a
                public final Object invoke(Object obj) {
                    return ChassisCameraPlugin.scanImageForBarcode$lambda$0(result, this, (List) obj);
                }
            };
            Intrinsics.checkNotNull(taskA0.addOnSuccessListener(new OnSuccessListener() { // from class: ik.b
                public final void onSuccess(Object obj) {
                    function1.invoke(obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: ik.c
                public final void onFailure(Exception exc) {
                    ChassisCameraPlugin.scanImageForBarcode$lambda$2(result, exc);
                }
            }));
        } catch (Exception e) {
            result.error("ScanException", e.getMessage(), (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit scanImageForBarcode$lambda$0(MethodChannel.Result result, ChassisCameraPlugin chassisCameraPlugin, List list) {
        if (list.isEmpty()) {
            result.success((Object) null);
        } else {
            a aVar = (a) list.get(0);
            result.success(MapsKt.mapOf(new Pair[]{TuplesKt.to("value", aVar.c()), TuplesKt.to("valueType", chassisCameraPlugin.getBarcodeTypeName(aVar.d())), TuplesKt.to("barcodeType", chassisCameraPlugin.getBarcodeFormatName(aVar.b()))}));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scanImageForBarcode$lambda$2(MethodChannel.Result result, Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "e");
        result.error("ScanError", exc.getMessage(), (Object) null);
    }

    private final void setTorch(boolean torchOn) throws CameraAccessException {
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            context = null;
        }
        Object systemService = context.getSystemService("camera");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        CameraManager cameraManager = (CameraManager) systemService;
        cameraManager.setTorchMode(cameraManager.getCameraIdList()[0], torchOn);
    }

    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "com.disney.chassis_camera");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
    }

    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
    }

    public void onMethodCall(@NotNull MethodCall call, @NotNull final MethodChannel.Result result) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
        if (Intrinsics.areEqual(call.method, "getPlatformVersion")) {
            result.success("Android " + Build.VERSION.RELEASE);
            return;
        }
        if (Intrinsics.areEqual(call.method, "processImage")) {
            return;
        }
        Context context = null;
        if (Intrinsics.areEqual(call.method, "scanCode")) {
            be0.b bVarA = new be0.b.a().b(0, new int[0]).a();
            Intrinsics.checkNotNullExpressionValue(bVarA, "build(...)");
            Context context2 = this.context;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            } else {
                context = context2;
            }
            be0.a aVarA = be0.c.a(context, bVarA);
            Intrinsics.checkNotNullExpressionValue(aVarA, "getClient(...)");
            Task taskB = aVarA.b();
            final Function1 function1 = new Function1() { // from class: ik.d
                public final Object invoke(Object obj) {
                    return ChassisCameraPlugin.onMethodCall$lambda$0(result, (yd0.a) obj);
                }
            };
            taskB.addOnSuccessListener(new OnSuccessListener() { // from class: ik.e
                public final void onSuccess(Object obj) {
                    function1.invoke(obj);
                }
            }).addOnCanceledListener(new OnCanceledListener() { // from class: ik.f
                public final void onCanceled() {
                    result.error("BarcodeCancel", null, null);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: ik.g
                public final void onFailure(Exception exc) {
                    ChassisCameraPlugin.onMethodCall$lambda$3(result, exc);
                }
            });
            return;
        }
        if (Intrinsics.areEqual(call.method, "scanImageForBarcode")) {
            byte[] bArr = (byte[]) call.argument("bytes");
            Integer num = (Integer) call.argument("width");
            Integer num2 = (Integer) call.argument("height");
            Integer num3 = (Integer) call.argument("rotation");
            if (bArr == null || num == null || num2 == null || num3 == null) {
                result.error("InvalidArguments", "Missing required arguments", (Object) null);
                return;
            } else {
                scanImageForBarcode(bArr, num.intValue(), num2.intValue(), num3.intValue(), result);
                return;
            }
        }
        if (Intrinsics.areEqual(call.method, "setTorch")) {
            Boolean bool = (Boolean) call.argument("torchOn");
            if (bool != null) {
                setTorch(bool.booleanValue());
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(call.method, "isTorchOn")) {
            result.success(Boolean.valueOf(isTorchOn()));
            return;
        }
        if (!Intrinsics.areEqual(call.method, "saveToLocalPhotos")) {
            result.notImplemented();
            return;
        }
        String str = (String) call.argument("imagePath");
        String str2 = (String) call.argument("imageName");
        if (str == null || str2 == null) {
            return;
        }
        saveToLocalPhotos(str, str2);
    }
}
