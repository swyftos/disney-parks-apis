package co.ujet.android.api.lib;

import co.ujet.android.commons.domain.MediaFile;
import java.io.File;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/api/lib/MultipartContent;", "", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class MultipartContent {
    public final String a;
    public final String b;
    public final File c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/api/lib/MultipartContent$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nMultipartContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipartContent.kt\nco/ujet/android/api/lib/MultipartContent$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n11102#2:57\n11437#2,3:58\n37#3,2:61\n37#3,2:80\n1611#4,9:63\n1863#4:72\n1864#4:74\n1620#4:75\n1557#4:76\n1628#4,3:77\n1#5:73\n*S KotlinDebug\n*F\n+ 1 MultipartContent.kt\nco/ujet/android/api/lib/MultipartContent$Companion\n*L\n45#1:57\n45#1:58,3\n46#1:61,2\n51#1:80,2\n49#1:63,9\n49#1:72\n49#1:74\n49#1:75\n50#1:76\n50#1:77,3\n49#1:73\n*E\n"})
    public static final class Companion {
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    public MultipartContent(MediaFile mediaFile, String str, String str2, String str3, int i) {
        mediaFile = (i & 1) != 0 ? null : mediaFile;
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        str3 = (i & 8) != 0 ? null : str3;
        this.a = str2;
        this.b = str3;
        File file = mediaFile != null ? mediaFile.getFile() : null;
        this.c = file;
        if (MediaFile.Type.Video == (mediaFile != null ? mediaFile.getType() : null)) {
            this.f = "video/mp4";
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            this.d = b.a(new Object[]{mediaFile.getLocalId()}, 1, Locale.US, "videos_%d.mp4", "format(...)");
            if (str == null) {
                str = JingleFileTransferChild.ELEMENT;
            }
            this.e = str;
        } else if (mediaFile != null) {
            this.f = "image/jpeg";
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            this.d = b.a(new Object[]{mediaFile.getLocalId()}, 1, Locale.US, "photos_%d.jpg", "format(...)");
            if (str == null) {
                str = JingleFileTransferChild.ELEMENT;
            }
            this.e = str;
        } else {
            this.d = null;
            this.e = str;
            this.f = null;
        }
        this.g = file != null;
    }
}
