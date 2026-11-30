package apptentive.com.android.feedback.utils;

import apptentive.com.android.feedback.model.payloads.Payload;
import apptentive.com.android.feedback.model.payloads.PayloadPart;
import apptentive.com.android.feedback.payload.MediaType;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0002\u0014\u0015B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\nJ\u0010\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lapptentive/com/android/feedback/utils/MultipartParser;", "", "inputStream", "Ljava/io/InputStream;", "boundary", "", "(Ljava/io/InputStream;Ljava/lang/String;)V", "getInputStream", "()Ljava/io/InputStream;", "numberOfParts", "", "getNumberOfParts", "()I", "ranges", "", "Lkotlin/ranges/LongRange;", "getPartAtIndex", "Lapptentive/com/android/feedback/utils/MultipartParser$Part;", "index", "getPartRanges", "Companion", "Part", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MultipartParser {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String boundary;

    @NotNull
    private final InputStream inputStream;

    @NotNull
    private final List<LongRange> ranges;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u0007J\u0018\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/utils/MultipartParser$Companion;", "", "()V", "getEndOfHeaders", "", "inputStream", "Ljava/io/InputStream;", "(Ljava/io/InputStream;)Ljava/lang/Long;", "parsePart", "Lapptentive/com/android/feedback/utils/MultipartParser$Part;", "range", "Lkotlin/ranges/LongRange;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Long getEndOfHeaders(InputStream inputStream) throws IOException {
            byte[] bytes = "\r\n\r\n".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            long jSearch = new StreamSearcher(bytes).search(inputStream);
            if (jSearch == -1) {
                return null;
            }
            return Long.valueOf(jSearch);
        }

        @Nullable
        public final Part parsePart(@NotNull InputStream inputStream, @NotNull LongRange range) throws IOException {
            Intrinsics.checkNotNullParameter(inputStream, "inputStream");
            Intrinsics.checkNotNullParameter(range, "range");
            long first = range.getFirst();
            inputStream.reset();
            inputStream.skip(first);
            Long endOfHeaders = getEndOfHeaders(inputStream);
            if (endOfHeaders == null) {
                return null;
            }
            inputStream.reset();
            inputStream.skip(first);
            int iLongValue = ((int) endOfHeaders.longValue()) - 2;
            byte[] bArr = new byte[iLongValue];
            inputStream.read(bArr, 0, iLongValue);
            inputStream.skip(2L);
            int iCount = (CollectionsKt.count(range) - ((int) endOfHeaders.longValue())) - 3;
            byte[] bArr2 = new byte[iCount];
            inputStream.read(bArr2, 0, iCount);
            return new Part(new String(bArr, Charsets.UTF_8), bArr2, null, null, 12, null);
        }

        private Companion() {
        }
    }

    public MultipartParser(@NotNull InputStream inputStream, @NotNull String str) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(str, "boundary");
        this.inputStream = inputStream;
        this.boundary = str;
        List<LongRange> partRanges = getPartRanges();
        this.ranges = partRanges == null ? new ArrayList<>() : partRanges;
    }

    private final List<LongRange> getPartRanges() throws IOException {
        byte[] bytes = (Payload.TWO_HYPHENS + this.boundary).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        StreamSearcher streamSearcher = new StreamSearcher(bytes);
        ArrayList arrayList = new ArrayList();
        long j = 0;
        long j2 = 0;
        while (true) {
            long jSearch = streamSearcher.search(this.inputStream);
            if (jSearch == -1) {
                return null;
            }
            int i = this.inputStream.read();
            int i2 = this.inputStream.read();
            if (j2 > j) {
                arrayList.add(new LongRange(j2, (j2 + jSearch) - ((long) (this.boundary.length() + 2))));
            }
            if (i == 45 && i2 == 45) {
                return arrayList;
            }
            if (i != 13 || i2 != 10) {
                return null;
            }
            j2 += jSearch + ((long) 2);
            j = 0;
        }
    }

    @NotNull
    public final InputStream getInputStream() {
        return this.inputStream;
    }

    public final int getNumberOfParts() {
        return this.ranges.size();
    }

    @Nullable
    public final Part getPartAtIndex(int index) {
        if (index > getNumberOfParts()) {
            return null;
        }
        return INSTANCE.parsePart(this.inputStream, this.ranges.get(index));
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001d"}, d2 = {"Lapptentive/com/android/feedback/utils/MultipartParser$Part;", "Lapptentive/com/android/feedback/model/payloads/PayloadPart;", "multipartHeaders", "", "content", "", "contentType", "Lapptentive/com/android/feedback/payload/MediaType;", "parameterName", "(Ljava/lang/String;[BLapptentive/com/android/feedback/payload/MediaType;Ljava/lang/String;)V", "getContent", "()[B", "getContentType", "()Lapptentive/com/android/feedback/payload/MediaType;", "getMultipartHeaders", "()Ljava/lang/String;", "getParameterName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Part implements PayloadPart {

        @NotNull
        private final byte[] content;

        @NotNull
        private final MediaType contentType;

        @NotNull
        private final String multipartHeaders;

        @Nullable
        private final String parameterName;

        public Part(@NotNull String str, @NotNull byte[] bArr, @NotNull MediaType mediaType, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(str, "multipartHeaders");
            Intrinsics.checkNotNullParameter(bArr, "content");
            Intrinsics.checkNotNullParameter(mediaType, "contentType");
            this.multipartHeaders = str;
            this.content = bArr;
            this.contentType = mediaType;
            this.parameterName = str2;
        }

        public static /* synthetic */ Part copy$default(Part part, String str, byte[] bArr, MediaType mediaType, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = part.getMultipartHeaders();
            }
            if ((i & 2) != 0) {
                bArr = part.getContent();
            }
            if ((i & 4) != 0) {
                mediaType = part.getContentType();
            }
            if ((i & 8) != 0) {
                str2 = part.getParameterName();
            }
            return part.copy(str, bArr, mediaType, str2);
        }

        @NotNull
        public final String component1() {
            return getMultipartHeaders();
        }

        @NotNull
        public final byte[] component2() {
            return getContent();
        }

        @NotNull
        public final MediaType component3() {
            return getContentType();
        }

        @Nullable
        public final String component4() {
            return getParameterName();
        }

        @NotNull
        public final Part copy(@NotNull String multipartHeaders, @NotNull byte[] content, @NotNull MediaType contentType, @Nullable String parameterName) {
            Intrinsics.checkNotNullParameter(multipartHeaders, "multipartHeaders");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return new Part(multipartHeaders, content, contentType, parameterName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(Part.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type apptentive.com.android.feedback.utils.MultipartParser.Part");
            Part part = (Part) other;
            return Intrinsics.areEqual(getMultipartHeaders(), part.getMultipartHeaders()) && Arrays.equals(getContent(), part.getContent());
        }

        @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
        @NotNull
        public byte[] getContent() {
            return this.content;
        }

        @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
        @NotNull
        public String getContentDisposition() {
            return PayloadPart.DefaultImpls.getContentDisposition(this);
        }

        @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
        @NotNull
        public MediaType getContentType() {
            return this.contentType;
        }

        @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
        @Nullable
        public String getFilename() {
            return PayloadPart.DefaultImpls.getFilename(this);
        }

        @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
        @NotNull
        public String getMultipartHeaders() {
            return this.multipartHeaders;
        }

        @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
        @Nullable
        public String getParameterName() {
            return this.parameterName;
        }

        public int hashCode() {
            return (getMultipartHeaders().hashCode() * 31) + Arrays.hashCode(getContent());
        }

        @NotNull
        public String toString() {
            return "Part(multipartHeaders=" + getMultipartHeaders() + ", content=" + Arrays.toString(getContent()) + ", contentType=" + getContentType() + ", parameterName=" + getParameterName() + ')';
        }

        public /* synthetic */ Part(String str, byte[] bArr, MediaType mediaType, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, bArr, (i & 4) != 0 ? MediaType.INSTANCE.getApplicationOctetStream() : mediaType, (i & 8) != 0 ? null : str2);
        }
    }
}
