package com.mrousavy.camera.react;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.mrousavy.camera.core.CameraSession;
import com.mrousavy.camera.core.CameraSession_PhotoKt;
import com.mrousavy.camera.core.Photo;
import com.mrousavy.camera.core.types.TakePhotoOptions;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0087@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/mrousavy/camera/react/CameraView;", "Lcom/facebook/react/bridge/ReadableMap;", "optionsMap", "Lcom/facebook/react/bridge/WritableMap;", "takePhoto", "(Lcom/mrousavy/camera/react/CameraView;Lcom/facebook/react/bridge/ReadableMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CameraView_TakePhotoKt {

    /* JADX INFO: renamed from: com.mrousavy.camera.react.CameraView_TakePhotoKt$takePhoto$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CameraView_TakePhotoKt.takePhoto(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @SuppressLint({"UnsafeOptInUsageError"})
    @Nullable
    public static final Object takePhoto(@NotNull CameraView cameraView, @NotNull ReadableMap readableMap, @NotNull Continuation<? super WritableMap> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objTakePhoto = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objTakePhoto);
            Log.i("CameraView.takePhoto", "Taking photo... Options: " + readableMap.toHashMap());
            TakePhotoOptions.Companion companion = TakePhotoOptions.INSTANCE;
            Context context = cameraView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TakePhotoOptions takePhotoOptionsFromJS = companion.fromJS(context, readableMap);
            CameraSession cameraSession = cameraView.getCameraSession();
            anonymousClass1.label = 1;
            objTakePhoto = CameraSession_PhotoKt.takePhoto(cameraSession, takePhotoOptionsFromJS, anonymousClass1);
            if (objTakePhoto == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objTakePhoto);
        }
        Photo photo = (Photo) objTakePhoto;
        Log.i("CameraView.takePhoto", "Successfully captured " + photo.getWidth() + " x " + photo.getHeight() + " photo!");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(TCEventPropertiesNames.TCE_PATH, photo.getPath());
        writableMapCreateMap.putInt("width", photo.getWidth());
        writableMapCreateMap.putInt("height", photo.getHeight());
        writableMapCreateMap.putString("orientation", photo.getOrientation().getUnionValue());
        writableMapCreateMap.putBoolean("isRawPhoto", false);
        writableMapCreateMap.putBoolean("isMirrored", photo.isMirrored());
        Intrinsics.checkNotNull(writableMapCreateMap);
        return writableMapCreateMap;
    }
}
