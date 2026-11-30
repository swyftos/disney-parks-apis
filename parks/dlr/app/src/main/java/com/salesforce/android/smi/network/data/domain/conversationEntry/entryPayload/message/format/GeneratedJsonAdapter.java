package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.richLink.LinkItem;
import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.m;
import com.squareup.moshi.s;
import com.squareup.moshi.v;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mk0.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat_RichLinkFormatJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat_RichLinkFormatJsonAdapter;", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$RichLinkFormat;", "Lcom/squareup/moshi/v;", "moshi", "<init>", "(Lcom/squareup/moshi/v;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/m;", "reader", "fromJson", "(Lcom/squareup/moshi/m;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$RichLinkFormat;", "Lcom/squareup/moshi/s;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/s;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$RichLinkFormat;)V", "Lcom/squareup/moshi/m$a;", "options", "Lcom/squareup/moshi/m$a;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset$RichLinkImage;", "nullableRichLinkImageAdapter", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/richLink/LinkItem;", "linkItemAdapter", "nullableStringAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStaticContentFormat_RichLinkFormatJsonAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticContentFormat_RichLinkFormatJsonAdapter.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat_RichLinkFormatJsonAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
public final class GeneratedJsonAdapter extends h<StaticContentFormat.RichLinkFormat> {

    @Nullable
    private volatile Constructor<StaticContentFormat.RichLinkFormat> constructorRef;

    @NotNull
    private final h<LinkItem> linkItemAdapter;

    @NotNull
    private final h<FileAsset.ImageAsset.RichLinkImage> nullableRichLinkImageAdapter;

    @NotNull
    private final h<String> nullableStringAdapter;

    @NotNull
    private final m.a options;

    public GeneratedJsonAdapter(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "moshi");
        m.a aVarA = m.a.a(new String[]{"image", "linkItem", "text"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        h<FileAsset.ImageAsset.RichLinkImage> hVarF = vVar.f(FileAsset.ImageAsset.RichLinkImage.class, SetsKt.emptySet(), "image");
        Intrinsics.checkNotNullExpressionValue(hVarF, "adapter(...)");
        this.nullableRichLinkImageAdapter = hVarF;
        h<LinkItem> hVarF2 = vVar.f(LinkItem.class, SetsKt.emptySet(), "linkItem");
        Intrinsics.checkNotNullExpressionValue(hVarF2, "adapter(...)");
        this.linkItemAdapter = hVarF2;
        h<String> hVarF3 = vVar.f(String.class, SetsKt.emptySet(), "text");
        Intrinsics.checkNotNullExpressionValue(hVarF3, "adapter(...)");
        this.nullableStringAdapter = hVarF3;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(56);
        sb.append("GeneratedJsonAdapter(");
        sb.append("StaticContentFormat.RichLinkFormat");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.j */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public StaticContentFormat.RichLinkFormat m349fromJson(@NotNull m reader) throws IllegalAccessException, j, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.n();
        FileAsset.ImageAsset.RichLinkImage richLinkImage = null;
        LinkItem linkItem = null;
        String str = null;
        int i = -1;
        while (reader.D()) {
            int iK0 = reader.k0(this.options);
            if (iK0 == -1) {
                reader.r0();
                reader.v0();
            } else if (iK0 == 0) {
                richLinkImage = (FileAsset.ImageAsset.RichLinkImage) this.nullableRichLinkImageAdapter.fromJson(reader);
                i = -2;
            } else if (iK0 == 1) {
                linkItem = (LinkItem) this.linkItemAdapter.fromJson(reader);
                if (linkItem == null) {
                    j jVarX = c.x("linkItem", "linkItem", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarX, "unexpectedNull(...)");
                    throw jVarX;
                }
            } else if (iK0 == 2) {
                str = (String) this.nullableStringAdapter.fromJson(reader);
            }
        }
        reader.u();
        if (i == -2) {
            if (linkItem != null) {
                return new StaticContentFormat.RichLinkFormat(richLinkImage, linkItem, str);
            }
            j jVarO = c.o("linkItem", "linkItem", reader);
            Intrinsics.checkNotNullExpressionValue(jVarO, "missingProperty(...)");
            throw jVarO;
        }
        Constructor<StaticContentFormat.RichLinkFormat> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = StaticContentFormat.RichLinkFormat.class.getDeclaredConstructor(FileAsset.ImageAsset.RichLinkImage.class, LinkItem.class, String.class, Integer.TYPE, c.c);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        if (linkItem != null) {
            StaticContentFormat.RichLinkFormat richLinkFormatNewInstance = declaredConstructor.newInstance(richLinkImage, linkItem, str, Integer.valueOf(i), null);
            Intrinsics.checkNotNullExpressionValue(richLinkFormatNewInstance, "newInstance(...)");
            return richLinkFormatNewInstance;
        }
        j jVarO2 = c.o("linkItem", "linkItem", reader);
        Intrinsics.checkNotNullExpressionValue(jVarO2, "missingProperty(...)");
        throw jVarO2;
    }

    public void toJson(@NotNull s writer, @Nullable StaticContentFormat.RichLinkFormat value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.q();
        writer.Q("image");
        this.nullableRichLinkImageAdapter.toJson(writer, value_.getImage());
        writer.Q("linkItem");
        this.linkItemAdapter.toJson(writer, value_.getLinkItem());
        writer.Q("text");
        this.nullableStringAdapter.toJson(writer, value_.getText());
        writer.H();
    }
}
