package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.richLink.LinkItem;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import com.squareup.moshi.q;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import tk0.a;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat_RichLinkFormatJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat_RichLinkFormatJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$RichLinkFormat;", "Lcom/squareup/moshi/q;", "moshi", "<init>", "(Lcom/squareup/moshi/q;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/i;", "reader", "fromJson", "(Lcom/squareup/moshi/i;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$RichLinkFormat;", "Lcom/squareup/moshi/o;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/o;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$RichLinkFormat;)V", "Lcom/squareup/moshi/i$a;", "options", "Lcom/squareup/moshi/i$a;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset$RichLinkImage;", "nullableRichLinkImageAdapter", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/richLink/LinkItem;", "linkItemAdapter", "nullableStringAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStaticContentFormat_RichLinkFormatJsonAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticContentFormat_RichLinkFormatJsonAdapter.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat_RichLinkFormatJsonAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
public final class GeneratedJsonAdapter extends JsonAdapter<StaticContentFormat.RichLinkFormat> {
    private volatile Constructor<StaticContentFormat.RichLinkFormat> constructorRef;
    private final JsonAdapter<LinkItem> linkItemAdapter;
    private final JsonAdapter<FileAsset.ImageAsset.RichLinkImage> nullableRichLinkImageAdapter;
    private final JsonAdapter<String> nullableStringAdapter;
    private final i.a options;

    public GeneratedJsonAdapter(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "moshi");
        i.a aVarA = i.a.a(new String[]{"image", "linkItem", "text"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        JsonAdapter<FileAsset.ImageAsset.RichLinkImage> jsonAdapterF = qVar.f(FileAsset.ImageAsset.RichLinkImage.class, SetsKt.emptySet(), "image");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF, "adapter(...)");
        this.nullableRichLinkImageAdapter = jsonAdapterF;
        JsonAdapter<LinkItem> jsonAdapterF2 = qVar.f(LinkItem.class, SetsKt.emptySet(), "linkItem");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF2, "adapter(...)");
        this.linkItemAdapter = jsonAdapterF2;
        JsonAdapter<String> jsonAdapterF3 = qVar.f(String.class, SetsKt.emptySet(), "text");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF3, "adapter(...)");
        this.nullableStringAdapter = jsonAdapterF3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(56);
        sb.append("GeneratedJsonAdapter(");
        sb.append("StaticContentFormat.RichLinkFormat");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.f */
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public StaticContentFormat.RichLinkFormat m106fromJson(i reader) throws f, IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.b();
        FileAsset.ImageAsset.RichLinkImage richLinkImage = null;
        LinkItem linkItem = null;
        String str = null;
        int i = -1;
        while (reader.l()) {
            int iX = reader.X(this.options);
            if (iX == -1) {
                reader.i0();
                reader.j0();
            } else if (iX == 0) {
                richLinkImage = (FileAsset.ImageAsset.RichLinkImage) this.nullableRichLinkImageAdapter.fromJson(reader);
                i = -2;
            } else if (iX == 1) {
                linkItem = (LinkItem) this.linkItemAdapter.fromJson(reader);
                if (linkItem == null) {
                    f fVarX = a.x("linkItem", "linkItem", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX, "unexpectedNull(...)");
                    throw fVarX;
                }
            } else if (iX == 2) {
                str = (String) this.nullableStringAdapter.fromJson(reader);
            }
        }
        reader.i();
        if (i == -2) {
            if (linkItem != null) {
                return new StaticContentFormat.RichLinkFormat(richLinkImage, linkItem, str);
            }
            f fVarO = a.o("linkItem", "linkItem", reader);
            Intrinsics.checkNotNullExpressionValue(fVarO, "missingProperty(...)");
            throw fVarO;
        }
        Constructor<StaticContentFormat.RichLinkFormat> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = StaticContentFormat.RichLinkFormat.class.getDeclaredConstructor(FileAsset.ImageAsset.RichLinkImage.class, LinkItem.class, String.class, Integer.TYPE, a.c);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        if (linkItem != null) {
            StaticContentFormat.RichLinkFormat richLinkFormatNewInstance = declaredConstructor.newInstance(richLinkImage, linkItem, str, Integer.valueOf(i), null);
            Intrinsics.checkNotNullExpressionValue(richLinkFormatNewInstance, "newInstance(...)");
            return richLinkFormatNewInstance;
        }
        f fVarO2 = a.o("linkItem", "linkItem", reader);
        Intrinsics.checkNotNullExpressionValue(fVarO2, "missingProperty(...)");
        throw fVarO2;
    }

    public void toJson(o writer, StaticContentFormat.RichLinkFormat value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.B("image");
        this.nullableRichLinkImageAdapter.toJson(writer, value_.getImage());
        writer.B("linkItem");
        this.linkItemAdapter.toJson(writer, value_.getLinkItem());
        writer.B("text");
        this.nullableStringAdapter.toJson(writer, value_.getText());
        writer.q();
    }
}
