package sg0;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcelable;
import android.provider.DocumentsContract;
import android.webkit.MimeTypeMap;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import io.flutter.plugin.common.MethodChannel;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.apache.tika.Tika;
import org.apache.tika.detect.Detector;
import org.apache.tika.io.TikaInputStream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u0010\u001a\u00020\u000f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u00020\u000f*\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ]\u0010#\u001a\u00020\u000f*\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\r0\u001ej\b\u0012\u0004\u0012\u00020\r`\u001f2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b%\u0010&JA\u0010)\u001a\u00020\u000f*\u00020\u00042\b\u0010'\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010(\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b)\u0010*J9\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\r0\u001ej\b\u0012\u0004\u0012\u00020\r`\u001f2\u001a\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u001ej\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\u001f¢\u0006\u0004\b+\u0010,J!\u00100\u001a\u00020\u000f*\u00020\u00042\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-H\u0002¢\u0006\u0004\b0\u00101J#\u00102\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b2\u00103J'\u00104\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b4\u00105J5\u00107\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.06H\u0002¢\u0006\u0004\b7\u00108J+\u0010<\u001a\u0016\u0012\u0004\u0012\u00020;\u0018\u00010\u001ej\n\u0012\u0004\u0012\u00020;\u0018\u0001`\u001f2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b<\u0010=J!\u0010>\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b@\u0010AJ!\u0010B\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020D2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\r2\u0006\u0010G\u001a\u00020DH\u0002¢\u0006\u0004\bH\u0010IJ'\u0010K\u001a\u00020\u00142\u0006\u0010J\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\bK\u0010LJ\u001f\u0010O\u001a\u00020N2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010M\u001a\u00020DH\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\bS\u0010TJ\u001f\u0010X\u001a\u00020\u000f2\u0006\u0010U\u001a\u00020N2\u0006\u0010W\u001a\u00020VH\u0002¢\u0006\u0004\bX\u0010YJ)\u0010Z\u001a\u0004\u0018\u00010.2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u000bH\u0007¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\\\u0010]J#\u0010_\u001a\u0004\u0018\u00010\r2\b\u0010^\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b_\u0010?J\u0017\u0010`\u001a\u00020\r2\u0006\u0010^\u001a\u00020\u0014H\u0002¢\u0006\u0004\b`\u0010]J\u0019\u0010a\u001a\u00020\u000f2\b\u0010U\u001a\u0004\u0018\u00010NH\u0002¢\u0006\u0004\ba\u0010b¨\u0006c"}, d2 = {"Lsg0/e;", "", "<init>", "()V", "Lsg0/c;", "Landroid/app/Activity;", "activity", "Landroid/content/Intent;", "data", "", "compressionQuality", "", "loadDataToMemory", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "y", "(Lsg0/c;Landroid/app/Activity;Landroid/content/Intent;IZLjava/lang/String;)V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", "bytes", "E", "(Landroid/content/Context;Landroid/net/Uri;[B)Landroid/net/Uri;", "C", "(Lsg0/c;)V", "isMultipleSelection", "withData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "allowedExtensions", "Lio/flutter/plugin/common/MethodChannel$Result;", "result", "D", "(Lsg0/c;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/ArrayList;Ljava/lang/Integer;Lio/flutter/plugin/common/MethodChannel$Result;)V", "m", "([B)Ljava/lang/String;", "fileName", "initialDirectory", "B", "(Lsg0/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[BLio/flutter/plugin/common/MethodChannel$Result;)V", "q", "(Ljava/util/ArrayList;)Ljava/util/ArrayList;", "", "Lsg0/a;", "files", "t", "(Lsg0/c;Ljava/util/List;)V", "p", "(Ljava/lang/String;[B)Ljava/lang/String;", "z", "(Landroid/app/Activity;Landroid/net/Uri;I)Landroid/net/Uri;", "", "e", "(Landroid/app/Activity;Landroid/net/Uri;ZLjava/util/List;)V", "Landroid/os/Bundle;", "bundle", "Landroid/os/Parcelable;", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "(Landroid/os/Bundle;)Ljava/util/ArrayList;", "n", "(Landroid/net/Uri;Landroid/content/Context;)Ljava/lang/String;", "v", "(Landroid/content/Context;Landroid/net/Uri;)Z", "l", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;", "Landroid/graphics/Bitmap$CompressFormat;", "i", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap$CompressFormat;", "format", "j", "(Landroid/graphics/Bitmap$CompressFormat;)Ljava/lang/String;", "originalImageUri", "g", "(Landroid/net/Uri;ILandroid/content/Context;)Landroid/net/Uri;", "compressFormat", "Ljava/io/File;", "h", "(Landroid/content/Context;Landroid/graphics/Bitmap$CompressFormat;)Ljava/io/File;", "u", "(Landroid/net/Uri;)Z", "f", "(Landroid/content/Context;)Z", "file", "Lsg0/a$a;", "fileInfo", "w", "(Ljava/io/File;Lsg0/a$a;)V", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "(Landroid/content/Context;Landroid/net/Uri;Z)Lsg0/a;", "r", "(Landroid/net/Uri;)Ljava/lang/String;", "treeUri", "o", "k", "A", "(Ljava/io/File;)V", "file_picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nFileUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileUtils.kt\ncom/mr/flutter/plugin/filepicker/FileUtils\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,658:1\n29#2:659\n29#2:666\n1#3:660\n774#4:661\n865#4,2:662\n739#4,9:667\n739#4,9:678\n37#5,2:664\n37#5,2:676\n37#5,2:687\n18#5:689\n*S KotlinDebug\n*F\n+ 1 FileUtils.kt\ncom/mr/flutter/plugin/filepicker/FileUtils\n*L\n156#1:659\n296#1:666\n164#1:661\n164#1:662,2\n605#1:667,9\n640#1:678,9\n180#1:664,2\n606#1:676,2\n640#1:687,2\n651#1:689\n*E\n"})
public final class e {

    @NotNull
    public static final e a = new e();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Bitmap.CompressFormat.values().length];
            try {
                iArr[Bitmap.CompressFormat.PNG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bitmap.CompressFormat.WEBP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.mr.flutter.plugin.filepicker.FileUtils$processFiles$1", f = "FileUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nFileUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileUtils.kt\ncom/mr/flutter/plugin/filepicker/FileUtils$processFiles$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,658:1\n808#2,11:659\n1869#2,2:670\n*S KotlinDebug\n*F\n+ 1 FileUtils.kt\ncom/mr/flutter/plugin/filepicker/FileUtils$processFiles$1\n*L\n98#1:659,11\n98#1:670,2\n*E\n"})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ Intent p;
        final /* synthetic */ c q;
        final /* synthetic */ Activity r;
        final /* synthetic */ int s;
        final /* synthetic */ boolean t;
        final /* synthetic */ String u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Intent intent, c cVar, Activity activity, int i, boolean z, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = intent;
            this.q = cVar;
            this.r = activity;
            this.s = i;
            this.t = z;
            this.u = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.p, this.q, this.r, this.s, this.t, this.u, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.p == null) {
                this.q.g("unknown_activity", "Unknown activity error, please fill an issue.");
                return Unit.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            if (this.p.getClipData() != null) {
                ClipData clipData = this.p.getClipData();
                Intrinsics.checkNotNull(clipData);
                int itemCount = clipData.getItemCount();
                for (int i = 0; i < itemCount; i++) {
                    ClipData clipData2 = this.p.getClipData();
                    Intrinsics.checkNotNull(clipData2);
                    Uri uri = clipData2.getItemAt(i).getUri();
                    e eVar = e.a;
                    Activity activity = this.r;
                    Intrinsics.checkNotNull(uri);
                    eVar.e(this.r, eVar.z(activity, uri, this.s), this.t, arrayList);
                }
                this.q.h(arrayList);
            } else if (this.p.getData() != null) {
                e eVar2 = e.a;
                Activity activity2 = this.r;
                Uri data = this.p.getData();
                Intrinsics.checkNotNull(data);
                Uri uriZ = eVar2.z(activity2, data, this.s);
                if (Intrinsics.areEqual(this.u, "dir")) {
                    Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uriZ, DocumentsContract.getTreeDocumentId(uriZ));
                    Intrinsics.checkNotNullExpressionValue(uriBuildDocumentUriUsingTree, "buildDocumentUriUsingTree(...)");
                    String strO = e.o(uriBuildDocumentUriUsingTree, this.r);
                    if (strO != null) {
                        this.q.h(strO);
                    } else {
                        this.q.g("unknown_path", "Failed to retrieve directory path.");
                    }
                } else {
                    eVar2.e(this.r, uriZ, this.t, arrayList);
                    eVar2.t(this.q, arrayList);
                }
            } else {
                Bundle extras = this.p.getExtras();
                if (extras == null || !extras.containsKey("selectedItems")) {
                    this.q.g("unknown_activity", "Unknown activity error, please fill an issue.");
                } else {
                    e eVar3 = e.a;
                    Bundle extras2 = this.p.getExtras();
                    Intrinsics.checkNotNull(extras2);
                    ArrayList arrayListS = eVar3.s(extras2);
                    if (arrayListS != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : arrayListS) {
                            if (obj2 instanceof Uri) {
                                arrayList2.add(obj2);
                            }
                        }
                        Activity activity3 = this.r;
                        boolean z = this.t;
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            e.a.e(activity3, (Uri) it.next(), z, arrayList);
                        }
                    }
                    this.q.h(arrayList);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private e() {
    }

    private final void A(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.listFiles() != null && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            for (File file2 : fileArrListFiles) {
                A(file2);
            }
        }
        file.delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Activity activity, Uri uri, boolean loadDataToMemory, List<sg0.a> files) throws Throwable {
        sg0.a aVarX = x(activity, uri, loadDataToMemory);
        if (aVarX != null) {
            files.add(aVarX);
        }
    }

    @JvmStatic
    public static final boolean f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            a.A(new File(context.getCacheDir().toString() + "/file_picker/"));
            return true;
        } catch (Exception e) {
            LogInstrumentation.e("FilePickerUtils", "There was an error while clearing cached files: " + e);
            return false;
        }
    }

    @JvmStatic
    @NotNull
    public static final Uri g(@NotNull Uri originalImageUri, int compressionQuality, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(originalImageUri, "originalImageUri");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(originalImageUri);
            try {
                e eVar = a;
                Bitmap.CompressFormat compressFormatI = eVar.i(context, originalImageUri);
                File fileH = eVar.h(context, compressFormatI);
                Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStreamOpenInputStream);
                FileOutputStream fileOutputStream = new FileOutputStream(fileH);
                bitmapDecodeStream.compress(compressFormatI, compressionQuality, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                Uri uriFromFile = Uri.fromFile(fileH);
                Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(inputStreamOpenInputStream, (Throwable) null);
                return uriFromFile;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStreamOpenInputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private final File h(Context context, Bitmap.CompressFormat compressFormat) throws IOException {
        File fileCreateTempFile = File.createTempFile("IMAGE_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + ComposeSessionReplayConstants.CacheKeys.SEPARATOR, "." + j(compressFormat), context.getCacheDir());
        Intrinsics.checkNotNullExpressionValue(fileCreateTempFile, "createTempFile(...)");
        return fileCreateTempFile;
    }

    private final Bitmap.CompressFormat i(Context context, Uri uri) {
        String strL = l(context, uri);
        Intrinsics.checkNotNull(strL);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = strL.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (Intrinsics.areEqual(upperCase, "PNG")) {
            return Bitmap.CompressFormat.PNG;
        }
        return Intrinsics.areEqual(upperCase, "WEBP") ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG;
    }

    private final String j(Bitmap.CompressFormat format) {
        int i = a.a[format.ordinal()];
        if (i != 1) {
            return i != 2 ? "jpeg" : "webp";
        }
        return "png";
    }

    private final String k(Uri treeUri) {
        List listEmptyList;
        String treeDocumentId = DocumentsContract.getTreeDocumentId(treeUri);
        Intrinsics.checkNotNull(treeDocumentId);
        List listSplit = new Regex(":").split(treeDocumentId, 0);
        if (!listSplit.isEmpty()) {
            ListIterator listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
                if (((String) listIterator.previous()).length() != 0) {
                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
            break;
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        if (strArr.length >= 2) {
            return strArr[1];
        }
        String str = File.separator;
        Intrinsics.checkNotNullExpressionValue(str, "separator");
        return str;
    }

    private final String l(Context context, Uri uri) {
        return MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @JvmStatic
    @Nullable
    public static final String n(@NotNull Uri uri, @NotNull Context context) {
        Exception exc;
        Uri uri2;
        String string;
        Throwable th;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        String str = null;
        try {
            if (Intrinsics.areEqual(uri.getScheme(), "content")) {
                uri2 = uri;
                Cursor cursorQuery = context.getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
                        } else {
                            string = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(cursorQuery, th);
                            throw th3;
                        }
                    }
                } else {
                    string = null;
                }
                try {
                    Unit unit = Unit.INSTANCE;
                    try {
                        CloseableKt.closeFinally(cursorQuery, (Throwable) null);
                    } catch (Exception e) {
                        exc = e;
                        str = string;
                        LogInstrumentation.e("FilePickerUtils", "Failed to handle file name: " + exc);
                        return str;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str = string;
                    th = th;
                    throw th;
                }
            } else {
                uri2 = uri;
                string = null;
            }
            if (string != null) {
                return string;
            }
            String path = uri2.getPath();
            if (path != null) {
                return StringsKt.substringAfterLast$default(path, '/', (String) null, 2, (Object) null);
            }
            return null;
        } catch (Exception e2) {
            exc = e2;
            LogInstrumentation.e("FilePickerUtils", "Failed to handle file name: " + exc);
            return str;
        }
    }

    @JvmStatic
    @Nullable
    public static final String o(@Nullable Uri treeUri, @NotNull Context context) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(context, "context");
        if (treeUri == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 30 && a.u(treeUri)) {
            String documentId = DocumentsContract.getDocumentId(treeUri);
            String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
            if (Intrinsics.areEqual(documentId, "downloads")) {
                return path;
            }
            Intrinsics.checkNotNull(documentId);
            if (new Regex("^ms[df]:.*").matches(documentId)) {
                return path + "/" + n(treeUri, context);
            }
            if (!StringsKt.startsWith$default(documentId, "raw:", false, 2, (Object) null)) {
                return null;
            }
            List listSplit = new Regex(":").split(documentId, 0);
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                ListIterator listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    }
                }
                listEmptyList = CollectionsKt.emptyList();
            }
            return ((String[]) listEmptyList.toArray(new String[0]))[1];
        }
        e eVar = a;
        String strR = eVar.r(treeUri);
        String str = File.separator;
        Intrinsics.checkNotNullExpressionValue(str, "separator");
        if (StringsKt.endsWith$default(strR, str, false, 2, (Object) null)) {
            strR = StringsKt.dropLast(strR, 1);
        }
        String strK = eVar.k(treeUri);
        Intrinsics.checkNotNullExpressionValue(str, "separator");
        if (StringsKt.endsWith$default(strK, str, false, 2, (Object) null)) {
            strK = StringsKt.dropLast(strK, 1);
        }
        if (strK.length() <= 0 || StringsKt.endsWith$default(strR, strK, false, 2, (Object) null)) {
            return strR;
        }
        Intrinsics.checkNotNullExpressionValue(str, "separator");
        if (StringsKt.startsWith$default(strK, str, false, 2, (Object) null)) {
            return strR + strK;
        }
        return strR + str + strK;
    }

    private final String p(String fileName, byte[] bytes) {
        String strDetect;
        Tika tika = new Tika();
        if (fileName == null || fileName.length() == 0) {
            strDetect = tika.detect(bytes);
        } else {
            Detector detector = tika.getDetector();
            TikaInputStream tikaInputStream = TikaInputStream.get(bytes);
            org.apache.tika.metadata.Metadata metadata = new org.apache.tika.metadata.Metadata();
            metadata.set("resourceName", fileName);
            strDetect = detector.detect(tikaInputStream, metadata).toString();
        }
        if (Intrinsics.areEqual(strDetect, "text/plain")) {
            return "*/*";
        }
        Intrinsics.checkNotNull(strDetect);
        return strDetect;
    }

    private final String r(Uri uri) {
        String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
        Intrinsics.checkNotNull(treeDocumentId);
        List listSplit$default = StringsKt.split$default(treeDocumentId, new String[]{":"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() <= 1) {
            return Environment.getExternalStorageDirectory() + "/" + CollectionsKt.last(listSplit$default);
        }
        String str = (String) listSplit$default.get(0);
        String str2 = (String) listSplit$default.get(1);
        if (StringsKt.equals("primary", str, true)) {
            return Environment.getExternalStorageDirectory() + "/" + str2;
        }
        return "/storage/" + str + "/" + str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayList<Parcelable> s(Bundle bundle) {
        return Build.VERSION.SDK_INT >= 33 ? bundle.getParcelableArrayList("selectedItems", Parcelable.class) : bundle.getParcelableArrayList("selectedItems");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(c cVar, List<sg0.a> list) {
        if (list.isEmpty()) {
            cVar.g("unknown_path", "Failed to retrieve path.");
        } else {
            cVar.h(list);
        }
    }

    private final boolean u(Uri uri) {
        return Intrinsics.areEqual(uri.getAuthority(), "com.android.providers.downloads.documents");
    }

    @JvmStatic
    public static final boolean v(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String strL = a.l(context, uri);
        if (strL == null) {
            return false;
        }
        return strL.contentEquals("jpg") || strL.contentEquals("jpeg") || strL.contentEquals("png") || strL.contentEquals("webp") || strL.contentEquals("heic") || strL.contentEquals("heif");
    }

    private final void w(File file, sg0.a.C0092a fileInfo) {
        try {
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                bufferedInputStream.read(bArr, 0, length);
                bufferedInputStream.close();
            } catch (FileNotFoundException e) {
                LogInstrumentation.e("FilePickerUtils", "File not found: " + e.getMessage(), null);
            } catch (IOException e2) {
                LogInstrumentation.e("FilePickerUtils", "Failed to close file streams: " + e2.getMessage(), null);
            }
            fileInfo.b(bArr);
        } catch (Exception e3) {
            LogInstrumentation.e("FilePickerUtils", "Failed to load bytes into memory with error " + e3 + ". Probably the file is too big to fit device memory. Bytes won't be added to the file this time.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00f5 A[Catch: IOException -> 0x00f1, TryCatch #5 {IOException -> 0x00f1, blocks: (B:42:0x00e7, B:44:0x00ed, B:48:0x00f5, B:50:0x00fa), top: B:77:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fa A[Catch: IOException -> 0x00f1, TRY_LEAVE, TryCatch #5 {IOException -> 0x00f1, blocks: (B:42:0x00e7, B:44:0x00ed, B:48:0x00f5, B:50:0x00fa), top: B:77:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0120 A[Catch: IOException -> 0x0124, TryCatch #4 {IOException -> 0x0124, blocks: (B:57:0x011a, B:59:0x0120, B:63:0x0128, B:65:0x012d), top: B:75:0x011a }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0128 A[Catch: IOException -> 0x0124, TryCatch #4 {IOException -> 0x0124, blocks: (B:57:0x011a, B:59:0x0120, B:63:0x0128, B:65:0x012d), top: B:75:0x011a }] */
    /* JADX WARN: Code duplicated, block: B:65:0x012d A[Catch: IOException -> 0x0124, TRY_LEAVE, TryCatch #4 {IOException -> 0x0124, blocks: (B:57:0x011a, B:59:0x0120, B:63:0x0128, B:65:0x012d), top: B:75:0x011a }] */
    /* JADX WARN: Code duplicated, block: B:75:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @JvmStatic
    @Nullable
    public static final sg0.a x(@NotNull Context context, @NotNull Uri uri, boolean withData) throws Throwable {
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        FileDescriptor fd;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        sg0.a.C0092a c0092a = new sg0.a.C0092a();
        String strN = n(uri, context);
        String str = context.getCacheDir().getAbsolutePath() + "/file_picker/" + System.currentTimeMillis() + "/" + (strN == null ? "unamed" : strN);
        File file = new File(str);
        if (!file.exists()) {
            FileOutputStream fileOutputStream2 = null;
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                        byte[] bArr = new byte[8192];
                        while (true) {
                            Intrinsics.checkNotNull(inputStreamOpenInputStream);
                            int i = inputStreamOpenInputStream.read(bArr);
                            if (i < 0) {
                                break;
                            }
                            bufferedOutputStream.write(bArr, 0, i);
                        }
                        bufferedOutputStream.flush();
                        try {
                            FileDescriptor fd2 = fileOutputStream.getFD();
                            if (fd2 != null) {
                                fd2.sync();
                            }
                            fileOutputStream.close();
                            inputStreamOpenInputStream.close();
                        } catch (IOException e) {
                            LogInstrumentation.e("FilePickerUtils", "Failed to close file streams: " + e.getMessage(), e);
                        }
                    } catch (Exception e2) {
                        inputStream = inputStreamOpenInputStream;
                        e = e2;
                        try {
                            LogInstrumentation.e("FilePickerUtils", "Failed to retrieve and cache file: " + e.getMessage(), e);
                            if (fileOutputStream != null) {
                                try {
                                    FileDescriptor fd3 = fileOutputStream.getFD();
                                    if (fd3 != null) {
                                        fd3.sync();
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                } catch (IOException e3) {
                                    LogInstrumentation.e("FilePickerUtils", "Failed to close file streams: " + e3.getMessage(), e3);
                                    return null;
                                }
                            } else {
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                            }
                            return null;
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream2 = fileOutputStream;
                            if (fileOutputStream2 != null) {
                                try {
                                    fd = fileOutputStream2.getFD();
                                    if (fd != null) {
                                        fd.sync();
                                    }
                                    if (fileOutputStream2 != null) {
                                        fileOutputStream2.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                } catch (IOException e4) {
                                    LogInstrumentation.e("FilePickerUtils", "Failed to close file streams: " + e4.getMessage(), e4);
                                    throw th;
                                }
                            } else {
                                if (fileOutputStream2 != null) {
                                    fileOutputStream2.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        inputStream = inputStreamOpenInputStream;
                        th = th2;
                        fileOutputStream2 = fileOutputStream;
                        if (fileOutputStream2 != null) {
                            fd = fileOutputStream2.getFD();
                            if (fd != null) {
                                fd.sync();
                            }
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } else {
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e5) {
                    inputStream = inputStreamOpenInputStream;
                    e = e5;
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    inputStream = inputStreamOpenInputStream;
                    th = th3;
                    if (fileOutputStream2 != null) {
                        fd = fileOutputStream2.getFD();
                        if (fd != null) {
                            fd.sync();
                        }
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    } else {
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    }
                    throw th;
                }
            } catch (Exception e6) {
                e = e6;
                inputStream = null;
                fileOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                inputStream = null;
            }
        }
        if (withData) {
            a.w(file, c0092a);
        }
        c0092a.d(str).c(strN).f(uri).e(file.length());
        return c0092a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Uri z(Activity activity, Uri uri, int compressionQuality) {
        if (compressionQuality > 0) {
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            if (v(applicationContext, uri)) {
                Context applicationContext2 = activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                return g(uri, compressionQuality, applicationContext2);
            }
        }
        return uri;
    }

    public final void B(@NotNull c cVar, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable byte[] bArr, @NotNull MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!cVar.v(result)) {
            c.INSTANCE.a(result);
            return;
        }
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        if (str != null && str.length() != 0) {
            intent.putExtra("android.intent.extra.TITLE", str);
        }
        cVar.q(bArr);
        if (!Intrinsics.areEqual("dir", str2)) {
            try {
                intent.setType(p(str, bArr));
            } catch (Throwable th) {
                intent.setType("*/*");
                LogInstrumentation.e("FilePickerDelegate", "Failed to detect mime type. " + th);
            }
        }
        if (str3 != null && str3.length() != 0) {
            intent.putExtra("android.provider.extra.INITIAL_URI", Uri.parse(str3));
        }
        if (intent.resolveActivity(cVar.getActivity().getPackageManager()) != null) {
            cVar.getActivity().startActivityForResult(intent, c.INSTANCE.c());
        } else {
            LogInstrumentation.e("FilePickerDelegate", "Can't find a valid activity to handle the request. Make sure you've a file explorer installed.");
            cVar.g("invalid_format_type", "Can't handle the provided file type.");
        }
    }

    public final void C(@NotNull c cVar) {
        Intent intent;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        if (cVar.getType() == null) {
            return;
        }
        if (Intrinsics.areEqual(cVar.getType(), "dir")) {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        } else if (Intrinsics.areEqual(cVar.getType(), "image/*")) {
            intent = new Intent("android.intent.action.PICK");
            intent.setDataAndType(Uri.parse(Environment.getExternalStorageDirectory().getPath() + File.separator), cVar.getType());
            intent.setType(cVar.getType());
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", cVar.getIsMultipleSelection());
            intent.putExtra("multi-pick", cVar.getIsMultipleSelection());
            String type = cVar.getType();
            if (type != null) {
                String str = StringsKt.contains$default(type, ",", false, 2, (Object) null) ? type : null;
                if (str != null && (listSplit$default = StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null)) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listSplit$default) {
                        if (((String) obj).length() > 0) {
                            arrayList.add(obj);
                        }
                    }
                    cVar.p(new ArrayList<>(arrayList));
                }
            }
            if (cVar.j() != null) {
                intent.putExtra("android.intent.extra.MIME_TYPES", cVar.j());
            }
        } else {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType(cVar.getType());
            ArrayList<String> arrayListJ = cVar.j();
            if (arrayListJ == null || arrayListJ.isEmpty()) {
                intent.putExtra("android.intent.extra.MIME_TYPES", intent.getType());
            } else {
                ArrayList<String> arrayListJ2 = cVar.j();
                Intrinsics.checkNotNull(arrayListJ2);
                intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) arrayListJ2.toArray(new String[0]));
            }
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", cVar.getIsMultipleSelection());
            intent.putExtra("multi-pick", cVar.getIsMultipleSelection());
        }
        if (intent.resolveActivity(cVar.getActivity().getPackageManager()) != null) {
            cVar.getActivity().startActivityForResult(intent, c.INSTANCE.b());
        } else {
            LogInstrumentation.e("FilePickerDelegate", "Can't find a valid activity to handle the request. Make sure you've a file explorer installed.");
            cVar.g("invalid_format_type", "Can't handle the provided file type.");
        }
    }

    public final void D(@Nullable c cVar, @Nullable String str, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull ArrayList<String> arrayList, @Nullable Integer num, @NotNull MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(arrayList, "allowedExtensions");
        Intrinsics.checkNotNullParameter(result, "result");
        if (cVar != null && !cVar.v(result)) {
            c.INSTANCE.a(result);
            return;
        }
        if (cVar != null) {
            cVar.w(str);
        }
        if (bool != null && cVar != null) {
            cVar.u(bool.booleanValue());
        }
        if (bool2 != null && cVar != null) {
            cVar.t(bool2.booleanValue());
        }
        if (cVar != null) {
            cVar.p(arrayList);
        }
        if (num != null && cVar != null) {
            cVar.r(num.intValue());
        }
        if (cVar != null) {
            C(cVar);
        }
    }

    @NotNull
    public final Uri E(@NotNull Context context, @NotNull Uri uri, @Nullable byte[] bytes) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri);
        if (outputStreamOpenOutputStream != null) {
            if (bytes != null) {
                try {
                    outputStreamOpenOutputStream.write(bytes);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(outputStreamOpenOutputStream, th);
                        throw th2;
                    }
                }
            }
            CloseableKt.closeFinally(outputStreamOpenOutputStream, (Throwable) null);
        }
        return uri;
    }

    @NotNull
    public final String m(@Nullable byte[] bytes) {
        String strDetect = new Tika().detect(bytes);
        Intrinsics.checkNotNull(strDetect);
        return StringsKt.substringAfter$default(strDetect, "/", (String) null, 2, (Object) null);
    }

    @NotNull
    public final ArrayList<String> q(@Nullable ArrayList<String> allowedExtensions) {
        if (allowedExtensions == null || allowedExtensions.isEmpty()) {
            return new ArrayList<>(CollectionsKt.listOf("*/*"));
        }
        ArrayList<String> arrayList = new ArrayList<>();
        int size = allowedExtensions.size();
        for (int i = 0; i < size; i++) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(allowedExtensions.get(i));
            if (mimeTypeFromExtension == null) {
                LogInstrumentation.w("FilePickerUtils", "Custom file type '" + ((Object) allowedExtensions.get(i)) + "' is unsupported and will not be filtered.");
                return new ArrayList<>(CollectionsKt.listOf("*/*"));
            }
            arrayList.add(mimeTypeFromExtension);
            if (Intrinsics.areEqual(allowedExtensions.get(i), "csv")) {
                arrayList.add("text/csv");
            }
        }
        LogInstrumentation.d("FilePickerUtils", "Custom file types are " + allowedExtensions + ". The mime types were detected as " + arrayList + ".");
        return arrayList;
    }

    public final void y(@NotNull c cVar, @NotNull Activity activity, @Nullable Intent intent, int i, boolean z, @NotNull String str) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        kotlinx.coroutines.i.d(q0.a(g1.b()), (CoroutineContext) null, (r0) null, new b(intent, cVar, activity, i, z, str, null), 3, (Object) null);
    }
}
