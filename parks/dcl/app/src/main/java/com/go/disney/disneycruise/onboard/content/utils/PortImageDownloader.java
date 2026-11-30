package com.go.disney.disneycruise.onboard.content.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.core.graphics.drawable.DrawableKt;
import com.go.disney.disneycruise.onboard.data.content.model.MapType;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;

/* JADX INFO: compiled from: PortImageDownloader.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 (2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0016\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0017H\u0002J\u0010\u0010'\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013¨\u0006)"}, d2 = {"Lcom/go/disney/disneycruise/onboard/content/utils/PortImageDownloader;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "job", "Lkotlinx/coroutines/CompletableJob;", "ioScope", "Lkotlinx/coroutines/CoroutineScope;", "getIoScope", "()Lkotlinx/coroutines/CoroutineScope;", "ioScope$delegate", "Lkotlin/Lazy;", "directory", "Ljava/io/File;", "kotlin.jvm.PlatformType", "Ljava/io/File;", "isPortImageDownloaded", "", "portId", "", "savePortImageToDirectory", "", JingleFileTransferChild.ELEMENT, "bitmap", "Landroid/graphics/Bitmap;", "savePortImage", "drawable", "Landroid/graphics/drawable/Drawable;", "startDownloadPortImageFromUrl", "imageUrl", "getImagePortShopping", "Landroid/net/Uri;", "stringToURL", "Ljava/net/URL;", "string", "getImageFile", "Companion", "dcl-onboard-content_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PortImageDownloader {
    private static final String SEMICOLON = ";";
    private static final String TYPE_IMAGE = ".JPG";
    private final Context context;
    private final File directory;

    /* JADX INFO: renamed from: ioScope$delegate, reason: from kotlin metadata */
    private final Lazy ioScope;
    private final CompletableJob job;

    public PortImageDownloader(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.job = SupervisorKt.SupervisorJob$default(null, 1, null);
        this.ioScope = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.onboard.content.utils.PortImageDownloader$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PortImageDownloader.ioScope_delegate$lambda$0(this.f$0);
            }
        });
        this.directory = context.getDir("portMapImages", 0);
    }

    public final Context getContext() {
        return this.context;
    }

    private final CoroutineScope getIoScope() {
        return (CoroutineScope) this.ioScope.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineScope ioScope_delegate$lambda$0(PortImageDownloader portImageDownloader) {
        return CoroutineScopeKt.CoroutineScope(portImageDownloader.job.plus(Dispatchers.getIO()));
    }

    public final boolean isPortImageDownloaded(String portId) {
        Intrinsics.checkNotNullParameter(portId, "portId");
        return getImageFile(portId).exists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void savePortImageToDirectory(File file, Bitmap bitmap) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.content.utils.PortImageDownloader$savePortImage$1, reason: invalid class name */
    /* JADX INFO: compiled from: PortImageDownloader.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.content.utils.PortImageDownloader$savePortImage$1", f = "PortImageDownloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Drawable $drawable;
        final /* synthetic */ String $portId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Drawable drawable, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$portId = str;
            this.$drawable = drawable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PortImageDownloader.this.new AnonymousClass1(this.$portId, this.$drawable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                File imageFile = PortImageDownloader.this.getImageFile(this.$portId);
                if (!imageFile.exists()) {
                    PortImageDownloader.this.savePortImageToDirectory(imageFile, DrawableKt.toBitmap$default(this.$drawable, 0, 0, null, 7, null));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void savePortImage(Drawable drawable, String portId) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(portId, "portId");
        BuildersKt__Builders_commonKt.launch$default(getIoScope(), null, null, new AnonymousClass1(portId, drawable, null), 3, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.content.utils.PortImageDownloader$startDownloadPortImageFromUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PortImageDownloader.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.content.utils.PortImageDownloader$startDownloadPortImageFromUrl$1", f = "PortImageDownloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @Instrumented
    static final class C13941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $imageUrl;
        final /* synthetic */ String $portId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13941(String str, String str2, Continuation<? super C13941> continuation) {
            super(2, continuation);
            this.$portId = str;
            this.$imageUrl = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PortImageDownloader.this.new C13941(this.$portId, this.$imageUrl, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13941) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!PortImageDownloader.this.isPortImageDownloaded(this.$portId)) {
                try {
                    URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(PortImageDownloader.this.stringToURL(this.$imageUrl).openConnection());
                    Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.connect();
                    InputStream inputStream = httpURLConnection.getInputStream();
                    Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                    Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(new BufferedInputStream(inputStream));
                    File imageFile = PortImageDownloader.this.getImageFile(this.$portId);
                    PortImageDownloader portImageDownloader = PortImageDownloader.this;
                    Intrinsics.checkNotNull(bitmapDecodeStream);
                    portImageDownloader.savePortImageToDirectory(imageFile, bitmapDecodeStream);
                } catch (Exception unused) {
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void startDownloadPortImageFromUrl(String imageUrl, String portId) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(portId, "portId");
        BuildersKt__Builders_commonKt.launch$default(getIoScope(), null, null, new C13941(portId, imageUrl, null), 3, null).start();
    }

    public final Uri getImagePortShopping(String portId) {
        Intrinsics.checkNotNullParameter(portId, "portId");
        File imageFile = getImageFile(portId);
        if (imageFile.exists()) {
            return Uri.fromFile(imageFile);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final URL stringToURL(String string) {
        return new URL(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getImageFile(String portId) {
        return new File(this.directory, MapType.PortShoppingMap.getValue() + StringsKt.substringBefore$default(portId, ";", (String) null, 2, (Object) null) + TYPE_IMAGE);
    }
}
