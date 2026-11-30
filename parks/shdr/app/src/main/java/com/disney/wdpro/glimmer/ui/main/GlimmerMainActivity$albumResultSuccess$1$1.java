package com.disney.wdpro.glimmer.ui.main;

import android.net.Uri;
import androidx.activity.ComponentActivity;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.glimmer.action.GlimmerActionConstants;
import com.disney.wdpro.glimmer.action.model.PicturePathData;
import com.disney.wdpro.glimmer.action.model.PicturePathModel;
import com.disney.wdpro.glimmer.utils.FileUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class GlimmerMainActivity$albumResultSuccess$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Uri $it;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ GlimmerMainActivity this$0;

    /* JADX INFO: renamed from: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$albumResultSuccess$1$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$ObjectRef $finalPath;
        final /* synthetic */ Uri $it;
        final /* synthetic */ String $path;
        int label;
        final /* synthetic */ GlimmerMainActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Ref$ObjectRef ref$ObjectRef, String str, GlimmerMainActivity glimmerMainActivity, Uri uri, Continuation continuation) {
            super(2, continuation);
            this.$finalPath = ref$ObjectRef;
            this.$path = str;
            this.this$0 = glimmerMainActivity;
            this.$it = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$finalPath, this.$path, this.this$0, this.$it, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Ref$ObjectRef ref$ObjectRef = this.$finalPath;
            String absolutePath = this.$path;
            String str = null;
            if (absolutePath != null) {
                ComponentActivity componentActivity = this.this$0;
                Uri uri = this.$it;
                if (StringsKt.endsWith(absolutePath, ".JPG", true) || StringsKt.endsWith(absolutePath, ".JPEG", true) || StringsKt.endsWith(absolutePath, ".PNG", true)) {
                    InputStream inputStreamOpenInputStream = componentActivity.getContentResolver().openInputStream(uri);
                    File file = new File(componentActivity.getCacheDir(), System.currentTimeMillis() + FacialPassConstants.PICTURE_FORMAT);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            Boxing.boxLong(ByteStreamsKt.copyTo$default(inputStreamOpenInputStream, fileOutputStream, 0, 2, null));
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    }
                    CloseableKt.closeFinally(fileOutputStream, null);
                    absolutePath = file.getAbsolutePath();
                }
                str = absolutePath;
            }
            ref$ObjectRef.element = str;
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GlimmerMainActivity$albumResultSuccess$1$1(Uri uri, GlimmerMainActivity glimmerMainActivity, Continuation continuation) {
        super(2, continuation);
        this.$it = uri;
        this.this$0 = glimmerMainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GlimmerMainActivity$albumResultSuccess$1$1(this.$it, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((GlimmerMainActivity$albumResultSuccess$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int iIntValue;
        int i;
        Ref$ObjectRef ref$ObjectRef;
        String str;
        int i2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            String realPathFromUri = FileUtils.INSTANCE.getRealPathFromUri(this.$it, this.this$0);
            Pair imageDimensions = this.this$0.getImageDimensions(this.$it);
            iIntValue = ((Number) imageDimensions.component1()).intValue();
            int iIntValue2 = ((Number) imageDimensions.component2()).intValue();
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = realPathFromUri;
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(ref$ObjectRef2, realPathFromUri, this.this$0, this.$it, null);
            this.L$0 = realPathFromUri;
            this.L$1 = ref$ObjectRef2;
            this.I$0 = iIntValue;
            this.I$1 = iIntValue2;
            this.label = 1;
            if (BuildersKt.withContext(io2, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = iIntValue2;
            ref$ObjectRef = ref$ObjectRef2;
            str = realPathFromUri;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$1;
            iIntValue = this.I$0;
            ref$ObjectRef = (Ref$ObjectRef) this.L$1;
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        PicturePathModel picturePathModel = new PicturePathModel(new PicturePathData(this.this$0.pictureId, (String) ref$ObjectRef.element, iIntValue, i));
        if (str == null) {
            i2 = 1001;
        } else {
            i2 = (iIntValue < 442 || i < 442 || StringsKt.endsWith(str, ".webp", true)) ? 10001 : 0;
        }
        picturePathModel.setResultCode(i2);
        this.this$0.getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getNAVIGATE_TO_SYSTEM_ALBUM_C(), picturePathModel);
        return Unit.INSTANCE;
    }
}
