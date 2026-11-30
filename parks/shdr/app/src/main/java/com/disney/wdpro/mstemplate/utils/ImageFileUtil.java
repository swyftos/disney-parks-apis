package com.disney.wdpro.mstemplate.utils;

import android.util.Base64;
import androidx.media3.common.MimeTypes;
import com.disney.wdpro.mstemplate.service.model.VideoTemplateClip;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.networkbench.agent.impl.harvest.InitUrlConnection;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.CharRange;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\f\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/mstemplate/utils/ImageFileUtil;", "", "<init>", "()V", "NAME_REGEX", "Lkotlin/text/Regex;", "CHAR_POOL", "", "", "ALLOW_MIMES", "", "", "parse", "Lcom/disney/wdpro/mstemplate/service/model/VideoTemplateClip;", "path", "order", "", "getMimeType", "file", "Ljava/io/File;", "randomString", SessionDescription.ATTR_LENGTH, "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ImageFileUtil {
    public static final ImageFileUtil INSTANCE = new ImageFileUtil();
    private static final Regex NAME_REGEX = new Regex("^[^\\s\\\\/:.*?\"<>|]+\\.\\w+$");
    private static final List<Character> CHAR_POOL = CollectionsKt.plus((Collection) CollectionsKt.plus((Iterable) new CharRange('a', 'z'), (Iterable) new CharRange('A', 'Z')), (Iterable) new CharRange('0', '9'));
    private static final Set<String> ALLOW_MIMES = SetsKt.setOf((Object[]) new String[]{"image/jpeg", MimeTypes.IMAGE_PNG, "image/gif", MimeTypes.IMAGE_WEBP, "image/svg+xml", MimeTypes.IMAGE_BMP, "image/x-icon", "image/vnd.microsoft.icon", "image/tiff"});

    private ImageFileUtil() {
    }

    private final String getMimeType(File file) {
        String extension = FilesKt.getExtension(file);
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = extension.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case 97669:
                return !lowerCase.equals("bmp") ? InitUrlConnection.CONTENT_TYPE_VALUE_STEAM : MimeTypes.IMAGE_BMP;
            case 102340:
                return !lowerCase.equals("gif") ? InitUrlConnection.CONTENT_TYPE_VALUE_STEAM : "image/gif";
            case 104085:
                return !lowerCase.equals("ico") ? InitUrlConnection.CONTENT_TYPE_VALUE_STEAM : "image/x-icon";
            case 105441:
                return !lowerCase.equals("jpg") ? InitUrlConnection.CONTENT_TYPE_VALUE_STEAM : "image/jpeg";
            case 111145:
                return !lowerCase.equals("png") ? InitUrlConnection.CONTENT_TYPE_VALUE_STEAM : MimeTypes.IMAGE_PNG;
            case 114276:
                return !lowerCase.equals("svg") ? InitUrlConnection.CONTENT_TYPE_VALUE_STEAM : "image/svg+xml";
            case 114833:
                return !lowerCase.equals("tif") ? InitUrlConnection.CONTENT_TYPE_VALUE_STEAM : "image/tiff";
            case 3226745:
                return !lowerCase.equals("icon") ? InitUrlConnection.CONTENT_TYPE_VALUE_STEAM : "image/vnd.microsoft.icon";
            case 3268712:
                return !lowerCase.equals("jpeg") ? InitUrlConnection.CONTENT_TYPE_VALUE_STEAM : "image/jpeg";
            case 3559925:
                return !lowerCase.equals("tiff") ? InitUrlConnection.CONTENT_TYPE_VALUE_STEAM : "image/tiff";
            case 3645340:
                return !lowerCase.equals("webp") ? InitUrlConnection.CONTENT_TYPE_VALUE_STEAM : MimeTypes.IMAGE_WEBP;
            default:
                return InitUrlConnection.CONTENT_TYPE_VALUE_STEAM;
        }
    }

    public final VideoTemplateClip parse(String path, int order) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        if (!file.exists()) {
            return null;
        }
        String name = file.getName();
        Regex regex = NAME_REGEX;
        Intrinsics.checkNotNull(name);
        if (!regex.matches(name)) {
            return null;
        }
        String mimeType = getMimeType(file);
        if (!ALLOW_MIMES.contains(mimeType)) {
            return null;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            String strEncodeToString = Base64.encodeToString(ByteStreamsKt.readBytes(fileInputStream), 2);
            CloseableKt.closeFinally(fileInputStream, null);
            Intrinsics.checkNotNull(strEncodeToString);
            return new VideoTemplateClip(name, mimeType, strEncodeToString, order);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    public final String randomString(int length) {
        if (1 > length || length >= 32) {
            throw new IllegalArgumentException("length must be 1..31");
        }
        IntRange intRange = new IntRange(1, length);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator it = intRange.iterator();
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            Character ch = (Character) CollectionsKt.random(CHAR_POOL, Random.Default);
            ch.charValue();
            arrayList.add(ch);
        }
        return CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
    }
}
