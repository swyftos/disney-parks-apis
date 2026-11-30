package p004i1;

import j1.DateInputFormat;
import j3.e;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import o3.TransformedText;
import o3.e1;
import o3.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\b\u0005*\u0001\u0015\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Li1/m5;", "Lo3/e1;", "Lj1/c1;", "dateInputFormat", "<init>", "(Lj1/c1;)V", "Lj3/e;", "text", "Lo3/c1;", "filter", "(Lj3/e;)Lo3/c1;", "b", "Lj1/c1;", "", "c", "I", "firstDelimiterOffset", "d", "secondDelimiterOffset", "e", "dateFormatLength", "i1/m5$a", "f", "Li1/m5$a;", "dateOffsetTranslator", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateVisualTransformation\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,446:1\n1188#2,3:447\n*S KotlinDebug\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateVisualTransformation\n*L\n431#1:447,3\n*E\n"})
final class m5 implements e1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final DateInputFormat dateInputFormat;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int firstDelimiterOffset;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int secondDelimiterOffset;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int dateFormatLength;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a dateOffsetTranslator = new a();

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, d2 = {"i1/m5$a", "Lo3/i0;", "", "offset", "originalToTransformed", "(I)I", "transformedToOriginal", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements i0 {
        a() {
        }

        @Override // o3.i0
        public int originalToTransformed(int offset) {
            if (offset < m5.this.firstDelimiterOffset) {
                return offset;
            }
            if (offset < m5.this.secondDelimiterOffset) {
                return offset + 1;
            }
            return offset <= m5.this.dateFormatLength ? offset + 2 : m5.this.dateFormatLength + 2;
        }

        @Override // o3.i0
        public int transformedToOriginal(int offset) {
            if (offset <= m5.this.firstDelimiterOffset - 1) {
                return offset;
            }
            if (offset <= m5.this.secondDelimiterOffset - 1) {
                return offset - 1;
            }
            return offset <= m5.this.dateFormatLength + 1 ? offset - 2 : m5.this.dateFormatLength;
        }
    }

    public m5(@NotNull DateInputFormat dateInputFormat) {
        this.dateInputFormat = dateInputFormat;
        this.firstDelimiterOffset = StringsKt.indexOf$default(dateInputFormat.getPatternWithDelimiters(), dateInputFormat.getDelimiter(), 0, false, 6, (Object) null);
        this.secondDelimiterOffset = StringsKt.lastIndexOf$default(dateInputFormat.getPatternWithDelimiters(), dateInputFormat.getDelimiter(), 0, false, 6, (Object) null);
        this.dateFormatLength = dateInputFormat.getPatternWithoutDelimiters().length();
    }

    @Override // o3.e1
    @NotNull
    public TransformedText filter(@NotNull e text) {
        int i6 = 0;
        String strSubstring = text.getText().length() > this.dateFormatLength ? StringsKt.substring(text.getText(), RangesKt.until(0, this.dateFormatLength)) : text.getText();
        String str = "";
        int i7 = 0;
        while (i6 < strSubstring.length()) {
            int i8 = i7 + 1;
            str = str + strSubstring.charAt(i6);
            if (i8 == this.firstDelimiterOffset || i7 + 2 == this.secondDelimiterOffset) {
                str = str + this.dateInputFormat.getDelimiter();
            }
            i6++;
            i7 = i8;
        }
        return new TransformedText(new e(str, null, 2, null), this.dateOffsetTranslator);
    }
}
