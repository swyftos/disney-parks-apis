package mh0;

import android.net.Uri;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001:\u0001\u000fB7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rj\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lmh0/a;", MMEConstants.EMPTY, MMEConstants.EMPTY, "path", "name", "Landroid/net/Uri;", "uri", MMEConstants.EMPTY, "size", MMEConstants.EMPTY, "bytes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;J[B)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "a", "()Ljava/util/HashMap;", "Ljava/lang/String;", "getPath", "()Ljava/lang/String;", "b", "getName", "c", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "d", "J", "getSize", "()J", "e", "[B", "getBytes", "()[B", "file_picker_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String path;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Uri uri;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long size;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final byte[] bytes;

    /* JADX INFO: renamed from: mh0.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001c¨\u0006\u001d"}, d2 = {"Lmh0/a$a;", MMEConstants.EMPTY, "<init>", "()V", MMEConstants.EMPTY, "path", "d", "(Ljava/lang/String;)Lmh0/a$a;", "name", "c", MMEConstants.EMPTY, "size", "e", "(J)Lmh0/a$a;", MMEConstants.EMPTY, "bytes", "b", "([B)Lmh0/a$a;", "Landroid/net/Uri;", "uri", "f", "(Landroid/net/Uri;)Lmh0/a$a;", "Lmh0/a;", "a", "()Lmh0/a;", "Ljava/lang/String;", "Landroid/net/Uri;", "J", "[B", "file_picker_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class C0069a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private String path;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private Uri uri;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private long size;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private byte[] bytes;

        public final a a() {
            return new a(this.path, this.name, this.uri, this.size, this.bytes);
        }

        public final C0069a b(byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            this.bytes = bytes;
            return this;
        }

        public final C0069a c(String name) {
            this.name = name;
            return this;
        }

        public final C0069a d(String path) {
            this.path = path;
            return this;
        }

        public final C0069a e(long size) {
            this.size = size;
            return this;
        }

        public final C0069a f(Uri uri) {
            this.uri = uri;
            return this;
        }
    }

    public a(String str, String str2, Uri uri, long j, byte[] bArr) {
        this.path = str;
        this.name = str2;
        this.uri = uri;
        this.size = j;
        this.bytes = bArr;
    }

    public final HashMap<String, Object> a() {
        return MapsKt.hashMapOf(new Pair[]{new Pair("path", this.path), new Pair("name", this.name), new Pair("size", Long.valueOf(this.size)), new Pair("bytes", this.bytes), new Pair("identifier", String.valueOf(this.uri))});
    }
}
