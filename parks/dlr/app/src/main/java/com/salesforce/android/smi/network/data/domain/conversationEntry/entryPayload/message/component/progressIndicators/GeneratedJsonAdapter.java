package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.progressIndicators;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ProgressIndicatorFormat;
import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.m;
import com.squareup.moshi.s;
import com.squareup.moshi.v;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import mk0.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.progressIndicators.ProgressIndicatorJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/progressIndicators/ProgressIndicatorJsonAdapter;", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/progressIndicators/ProgressIndicator;", "Lcom/squareup/moshi/v;", "moshi", "<init>", "(Lcom/squareup/moshi/v;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/m;", "reader", "fromJson", "(Lcom/squareup/moshi/m;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/progressIndicators/ProgressIndicator;", "Lcom/squareup/moshi/s;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/s;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/progressIndicators/ProgressIndicator;)V", "Lcom/squareup/moshi/m$a;", "options", "Lcom/squareup/moshi/m$a;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ProgressIndicatorFormat$Text;", "textAdapter", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/progressIndicators/ProgressIndicatorType;", "progressIndicatorTypeAdapter", "", "longAdapter", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends h<ProgressIndicator> {

    @NotNull
    private final h<Long> longAdapter;

    @NotNull
    private final m.a options;

    @NotNull
    private final h<ProgressIndicatorType> progressIndicatorTypeAdapter;

    @NotNull
    private final h<ProgressIndicatorFormat.Text> textAdapter;

    public GeneratedJsonAdapter(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "moshi");
        m.a aVarA = m.a.a(new String[]{"progressMessage", "indicatorType", "timestamp"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        h<ProgressIndicatorFormat.Text> hVarF = vVar.f(ProgressIndicatorFormat.Text.class, SetsKt.emptySet(), "progressMessage");
        Intrinsics.checkNotNullExpressionValue(hVarF, "adapter(...)");
        this.textAdapter = hVarF;
        h<ProgressIndicatorType> hVarF2 = vVar.f(ProgressIndicatorType.class, SetsKt.emptySet(), "indicatorType");
        Intrinsics.checkNotNullExpressionValue(hVarF2, "adapter(...)");
        this.progressIndicatorTypeAdapter = hVarF2;
        h<Long> hVarF3 = vVar.f(Long.TYPE, SetsKt.emptySet(), "timestamp");
        Intrinsics.checkNotNullExpressionValue(hVarF3, "adapter(...)");
        this.longAdapter = hVarF3;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(39);
        sb.append("GeneratedJsonAdapter(");
        sb.append("ProgressIndicator");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.j */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public ProgressIndicator m326fromJson(@NotNull m reader) throws j {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.n();
        ProgressIndicatorFormat.Text text = null;
        ProgressIndicatorType progressIndicatorType = null;
        Long l = null;
        while (reader.D()) {
            int iK0 = reader.k0(this.options);
            if (iK0 == -1) {
                reader.r0();
                reader.v0();
            } else if (iK0 == 0) {
                text = (ProgressIndicatorFormat.Text) this.textAdapter.fromJson(reader);
                if (text == null) {
                    j jVarX = c.x("progressMessage", "progressMessage", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarX, "unexpectedNull(...)");
                    throw jVarX;
                }
            } else if (iK0 == 1) {
                progressIndicatorType = (ProgressIndicatorType) this.progressIndicatorTypeAdapter.fromJson(reader);
                if (progressIndicatorType == null) {
                    j jVarX2 = c.x("indicatorType", "indicatorType", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarX2, "unexpectedNull(...)");
                    throw jVarX2;
                }
            } else if (iK0 == 2 && (l = (Long) this.longAdapter.fromJson(reader)) == null) {
                j jVarX3 = c.x("timestamp", "timestamp", reader);
                Intrinsics.checkNotNullExpressionValue(jVarX3, "unexpectedNull(...)");
                throw jVarX3;
            }
        }
        reader.u();
        if (text == null) {
            j jVarO = c.o("progressMessage", "progressMessage", reader);
            Intrinsics.checkNotNullExpressionValue(jVarO, "missingProperty(...)");
            throw jVarO;
        }
        if (progressIndicatorType == null) {
            j jVarO2 = c.o("indicatorType", "indicatorType", reader);
            Intrinsics.checkNotNullExpressionValue(jVarO2, "missingProperty(...)");
            throw jVarO2;
        }
        if (l != null) {
            return new ProgressIndicator(text, progressIndicatorType, l.longValue());
        }
        j jVarO3 = c.o("timestamp", "timestamp", reader);
        Intrinsics.checkNotNullExpressionValue(jVarO3, "missingProperty(...)");
        throw jVarO3;
    }

    public void toJson(@NotNull s writer, @Nullable ProgressIndicator value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.q();
        writer.Q("progressMessage");
        this.textAdapter.toJson(writer, value_.getProgressMessage());
        writer.Q("indicatorType");
        this.progressIndicatorTypeAdapter.toJson(writer, value_.getIndicatorType());
        writer.Q("timestamp");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getTimestamp()));
        writer.H();
    }
}
