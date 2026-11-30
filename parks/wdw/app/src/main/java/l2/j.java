package l2;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a*\u0010\t\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\f\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a*\u0010\u0014\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b\u0014\u0010\u0015\u001a*\u0010\u0016\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0080@¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080@¢\u0006\u0004\b\u0018\u0010\u0019\u001a$\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001b\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010 \u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0006H\u0001¢\u0006\u0004\b \u0010!\u001a\u001d\u0010#\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\u0006H\u0001¢\u0006\u0004\b#\u0010$\u001a\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&\"\u001c\u0010+\u001a\n (*\u0004\u0018\u00010'0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Landroid/content/Context;", "Ljava/io/File;", "file", "Landroid/net/Uri;", "i", "(Landroid/content/Context;Ljava/io/File;)Landroid/net/Uri;", "", "fileName", "ext", "f", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uri", "j", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;", "name", "", "m", "(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;)V", "Ljava/io/InputStream;", "inputStream", "p", "(Landroid/content/Context;Ljava/io/InputStream;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "(Landroid/content/Context;Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/OutputStream;", "fileOutputStream", "", "q", "(Ljava/io/InputStream;Ljava/io/OutputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contentUri", "l", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;)V", "dir", "d", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "h", "()Ljava/lang/String;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileUtilsExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileUtilsExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/FileUtilsExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
public final class j {
    private static final Logger a = Logger.getLogger("FileUtilsExt");

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Landroid/net/Uri;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Landroid/net/Uri;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.FileUtilsExtKt$createFileUri$2", f = "FileUtilsExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Uri>, Object> {
        int o;
        final /* synthetic */ Context p;
        final /* synthetic */ String q;
        final /* synthetic */ String r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, String str, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = context;
            this.q = str;
            this.r = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                return j.i(this.p, new File(j.e(this.p, null, 1, null), this.q + "." + this.r));
            } catch (Exception e) {
                j.a.log(Level.WARNING, "Failed to create new photo URI: " + e.getMessage());
                return null;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Uri> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Landroid/net/Uri;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Landroid/net/Uri;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.FileUtilsExtKt$saveMedia$2", f = "FileUtilsExt.kt", i = {}, l = {Ed448PrivateKeyParameters.SIGNATURE_SIZE}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Uri>, Object> {
        int o;
        final /* synthetic */ Context p;
        final /* synthetic */ File q;

        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Landroid/net/Uri;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.FileUtilsExtKt$saveMedia$2$1", f = "FileUtilsExt.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function1<Continuation<? super Uri>, Object> {
            Object o;
            int p;
            final /* synthetic */ Context q;
            final /* synthetic */ boolean r;
            final /* synthetic */ File s;
            final /* synthetic */ String t;
            final /* synthetic */ String u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, boolean z, File file, String str, String str2, Continuation<? super a> continuation) {
                super(1, continuation);
                this.q = context;
                this.r = z;
                this.s = file;
                this.t = str;
                this.u = str2;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.q, this.r, this.s, this.t, this.u, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException, FileNotFoundException {
                Uri uri;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.p;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Uri uri2 = (Uri) this.o;
                    ResultKt.throwOnFailure(obj);
                    return uri2;
                }
                ResultKt.throwOnFailure(obj);
                ContentResolver contentResolver = this.q.getContentResolver();
                if (contentResolver == null) {
                    return null;
                }
                boolean z = this.r;
                File file = this.s;
                String str = this.t;
                String str2 = this.u;
                if (z) {
                    uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else {
                    if (z) {
                        throw new NoWhenBranchMatchedException();
                    }
                    uri = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", FilesKt.getNameWithoutExtension(file));
                contentValues.put("mime_type", str);
                contentValues.put("relative_path", str2);
                Uri uriInsert = contentResolver.insert(uri, contentValues);
                if (uriInsert == null) {
                    return null;
                }
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                if (outputStreamOpenOutputStream != null) {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    this.o = uriInsert;
                    this.p = 1;
                    if (j.q(fileInputStream, outputStreamOpenOutputStream, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return uriInsert;
            }

            public final Object invoke(Continuation<? super Uri> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: sk0.j$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Landroid/net/Uri;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.FileUtilsExtKt$saveMedia$2$2", f = "FileUtilsExt.kt", i = {0}, l = {141}, m = "invokeSuspend", n = {"it"}, s = {"L$0"}, v = 1)
        @SourceDebugExtension({"SMAP\nFileUtilsExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileUtilsExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/FileUtilsExtKt$saveMedia$2$2\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,195:1\n36#2:196\n*S KotlinDebug\n*F\n+ 1 FileUtilsExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/FileUtilsExtKt$saveMedia$2$2\n*L\n142#1:196\n*E\n"})
        static final class C0055b extends SuspendLambda implements Function1<Continuation<? super Uri>, Object> {
            Object o;
            int p;
            final /* synthetic */ String q;
            final /* synthetic */ File r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0055b(String str, File file, Continuation<? super C0055b> continuation) {
                super(1, continuation);
                this.q = str;
                this.r = file;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C0055b(this.q, this.r, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                File file;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.p;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    File file2 = new File(Environment.getExternalStoragePublicDirectory(this.q), this.r.getName());
                    FileInputStream fileInputStream = new FileInputStream(this.r);
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    this.o = file2;
                    this.p = 1;
                    if (j.q(fileInputStream, fileOutputStream, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    file = file2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    file = (File) this.o;
                    ResultKt.throwOnFailure(obj);
                }
                return Uri.fromFile(file);
            }

            public final Object invoke(Continuation<? super Uri> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, File file, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = context;
            this.q = file;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.p, this.q, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    si0.a aVar = si0.a.a;
                    aVar.a(this.p);
                    String strD = aVar.d(this.q);
                    boolean zContains$default = strD != null ? StringsKt.contains$default(strD, "image/", false, 2, (Object) null) : false;
                    if (zContains$default) {
                        str = Environment.DIRECTORY_PICTURES;
                    } else {
                        if (zContains$default) {
                            throw new NoWhenBranchMatchedException();
                        }
                        str = Environment.DIRECTORY_DOWNLOADS;
                    }
                    String str2 = str;
                    rk0.a aVar2 = rk0.a.a;
                    a aVar3 = new a(this.p, zContains$default, this.q, strD, str2, null);
                    C0055b c0055b = new C0055b(str2, this.q, null);
                    this.o = 1;
                    obj = aVar2.a(29, aVar3, c0055b, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (Uri) obj;
            } catch (Exception e) {
                j.a.log(Level.WARNING, "Save media failed: " + e.getMessage());
                return null;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Uri> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljava/io/File;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/io/File;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.FileUtilsExtKt$writeToFile$2", f = "FileUtilsExt.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super File>, Object> {
        Object o;
        int p;
        final /* synthetic */ InputStream q;
        final /* synthetic */ Context r;
        final /* synthetic */ String s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(InputStream inputStream, Context context, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.q = inputStream;
            this.r = context;
            this.s = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.q, this.r, this.s, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    File file = (File) this.o;
                    ResultKt.throwOnFailure(obj);
                    return file;
                }
                ResultKt.throwOnFailure(obj);
                InputStream inputStream = this.q;
                if (inputStream == null) {
                    return null;
                }
                File file2 = new File(j.e(this.r, null, 1, null), this.s);
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                this.o = file2;
                this.p = 1;
                return j.q(inputStream, fileOutputStream, this) == coroutine_suspended ? coroutine_suspended : file2;
            } catch (Exception e) {
                j.a.log(Level.WARNING, "Failed to write file: " + e.getMessage());
                return null;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super File> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljava/io/File;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/io/File;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.FileUtilsExtKt$writeToFile$4", f = "FileUtilsExt.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super File>, Object> {
        int o;
        final /* synthetic */ Context p;
        final /* synthetic */ Uri q;
        final /* synthetic */ String r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, Uri uri, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.p = context;
            this.q = uri;
            this.r = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.p, this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = String.format(j.h(), Arrays.copyOf(new Object[]{Boxing.boxLong(System.currentTimeMillis())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(j.j(this.p, this.q));
                    Context context = this.p;
                    InputStream inputStreamOpenInputStream = context.getApplicationContext().getContentResolver().openInputStream(this.q);
                    String str2 = this.r;
                    if (str2 == null) {
                        str2 = str + "." + extensionFromMimeType;
                    }
                    this.o = 1;
                    obj = j.p(context, inputStreamOpenInputStream, str2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (File) obj;
            } catch (Exception e) {
                j.a.log(Level.WARNING, "failed to convert uri to file: " + e.getMessage());
                return null;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super File> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Object;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.FileUtilsExtKt$writeToFile$6", f = "FileUtilsExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Object>, Object> {
        int o;
        final /* synthetic */ InputStream p;
        final /* synthetic */ OutputStream q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(InputStream inputStream, OutputStream outputStream, Continuation<? super e> continuation) {
            super(2, continuation);
            this.p = inputStream;
            this.q = outputStream;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.p, this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                InputStream inputStream = this.p;
                if (inputStream == null) {
                    return null;
                }
                OutputStream outputStream = this.q;
                try {
                    try {
                        long jCopyTo$default = ByteStreamsKt.copyTo$default(inputStream, outputStream, 0, 2, (Object) null);
                        CloseableKt.closeFinally(outputStream, (Throwable) null);
                        Long lBoxLong = Boxing.boxLong(jCopyTo$default);
                        CloseableKt.closeFinally(inputStream, (Throwable) null);
                        return lBoxLong;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(outputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(inputStream, th3);
                        throw th4;
                    }
                }
            } catch (Exception e) {
                j.a.log(Level.WARNING, "Failed to write file: " + e.getMessage());
                return Unit.INSTANCE;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<Object> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static final File d(@NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "dir");
        File file = new File(context.getFilesDir(), str);
        file.mkdir();
        return file;
    }

    public static /* synthetic */ File e(Context context, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "smi";
        }
        return d(context, str);
    }

    @Nullable
    public static final Object f(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull Continuation<? super Uri> continuation) {
        return i.g(g1.b(), new a(context, str, str2, null), continuation);
    }

    public static /* synthetic */ Object g(Context context, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = h();
        }
        if ((i & 2) != 0) {
            str2 = "jpg";
        }
        return f(context, str, str2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h() {
        return UUID.randomUUID() + "-" + new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS", Locale.getDefault()).format(Long.valueOf(new Date().getTime()));
    }

    @Nullable
    public static final Uri i(@NotNull Context context, @Nullable File file) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (file != null) {
            try {
                return androidx.core.content.b.getUriForFile(context, context.getApplicationContext().getPackageName() + ".com.salesforce.android.smi.ui", file);
            } catch (Exception e2) {
                a.log(Level.WARNING, "Failed to get content URI: " + e2.getMessage());
            }
        }
        return null;
    }

    @Nullable
    public static final String j(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return context.getApplicationContext().getContentResolver().getType(uri);
    }

    @Nullable
    public static final Object k(@NotNull Context context, @NotNull File file, @NotNull Continuation<? super Uri> continuation) {
        return i.g(g1.b(), new b(context, file, null), continuation);
    }

    public static final void l(@NotNull Context context, @NotNull Uri uri, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(uri, "contentUri");
        Intrinsics.checkNotNullParameter(str, "name");
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(context.getContentResolver().getType(uri));
            intent.setFlags(intent.getFlags() + 1);
            intent.setFlags(intent.getFlags() + 67108864);
            intent.setClipData(new ClipData(str, new String[]{intent.getType()}, new ClipData.Item(uri)));
            intent.putExtra("android.intent.extra.STREAM", uri);
            context.startActivity(Intent.createChooser(intent, str));
        } catch (Exception e2) {
            a.log(Level.WARNING, "Failed to share file " + e2.getMessage());
        }
    }

    public static final void m(@NotNull Context context, @NotNull File file, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(str, "name");
        Uri uriI = i(context, file);
        if (uriI != null) {
            l(context, uriI, str);
        } else {
            a.log(Level.WARNING, "Failed to share content URI");
        }
    }

    public static /* synthetic */ void n(Context context, File file, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = file.getName();
            Intrinsics.checkNotNullExpressionValue(str, "getName(...)");
        }
        m(context, file, str);
    }

    @Nullable
    public static final Object o(@NotNull Context context, @NotNull Uri uri, @Nullable String str, @NotNull Continuation<? super File> continuation) {
        return i.g(g1.b(), new d(context, uri, str, null), continuation);
    }

    @Nullable
    public static final Object p(@NotNull Context context, @Nullable InputStream inputStream, @NotNull String str, @NotNull Continuation<? super File> continuation) {
        return i.g(g1.b(), new c(inputStream, context, str, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object q(InputStream inputStream, OutputStream outputStream, Continuation<Object> continuation) {
        return i.g(g1.b(), new e(inputStream, outputStream, null), continuation);
    }

    public static /* synthetic */ Object r(Context context, Uri uri, String str, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return o(context, uri, str, continuation);
    }
}
