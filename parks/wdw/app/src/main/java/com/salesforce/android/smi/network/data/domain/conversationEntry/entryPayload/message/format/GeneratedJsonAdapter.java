package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.richLink.LinkItem;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.internal.Util;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat_RichLinkFormatJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat_RichLinkFormatJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$RichLinkFormat;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "nullableRichLinkImageAdapter", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset$RichLinkImage;", "linkItemAdapter", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/richLink/LinkItem;", "nullableStringAdapter", "", "constructorRef", "Ljava/lang/reflect/Constructor;", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStaticContentFormat_RichLinkFormatJsonAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticContentFormat_RichLinkFormatJsonAdapter.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat_RichLinkFormatJsonAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
public final class GeneratedJsonAdapter extends JsonAdapter<StaticContentFormat.RichLinkFormat> {

    @Nullable
    private volatile Constructor<StaticContentFormat.RichLinkFormat> constructorRef;

    @NotNull
    private final JsonAdapter<LinkItem> linkItemAdapter;

    @NotNull
    private final JsonAdapter<FileAsset.ImageAsset.RichLinkImage> nullableRichLinkImageAdapter;

    @NotNull
    private final JsonAdapter<String> nullableStringAdapter;

    @NotNull
    private final JsonReader.Options options;

    public GeneratedJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of(new String[]{"image", "linkItem", "text"});
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(...)");
        this.options = optionsOf;
        JsonAdapter<FileAsset.ImageAsset.RichLinkImage> jsonAdapterAdapter = moshi.adapter(FileAsset.ImageAsset.RichLinkImage.class, SetsKt.emptySet(), "image");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        this.nullableRichLinkImageAdapter = jsonAdapterAdapter;
        JsonAdapter<LinkItem> jsonAdapterAdapter2 = moshi.adapter(LinkItem.class, SetsKt.emptySet(), "linkItem");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
        this.linkItemAdapter = jsonAdapterAdapter2;
        JsonAdapter<String> jsonAdapterAdapter3 = moshi.adapter(String.class, SetsKt.emptySet(), "text");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "adapter(...)");
        this.nullableStringAdapter = jsonAdapterAdapter3;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(56);
        sb.append("GeneratedJsonAdapter(");
        sb.append("StaticContentFormat.RichLinkFormat");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.JsonDataException */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public StaticContentFormat.RichLinkFormat m348fromJson(@NotNull JsonReader reader) throws IllegalAccessException, NoSuchMethodException, JsonDataException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        FileAsset.ImageAsset.RichLinkImage richLinkImage = null;
        LinkItem linkItem = null;
        String str = null;
        int i = -1;
        while (reader.hasNext()) {
            int iSelectName = reader.selectName(this.options);
            if (iSelectName == -1) {
                reader.skipName();
                reader.skipValue();
            } else if (iSelectName == 0) {
                richLinkImage = (FileAsset.ImageAsset.RichLinkImage) this.nullableRichLinkImageAdapter.fromJson(reader);
                i = -2;
            } else if (iSelectName == 1) {
                linkItem = (LinkItem) this.linkItemAdapter.fromJson(reader);
                if (linkItem == null) {
                    JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("linkItem", "linkItem", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(...)");
                    throw jsonDataExceptionUnexpectedNull;
                }
            } else if (iSelectName == 2) {
                str = (String) this.nullableStringAdapter.fromJson(reader);
            }
        }
        reader.endObject();
        if (i == -2) {
            if (linkItem != null) {
                return new StaticContentFormat.RichLinkFormat(richLinkImage, linkItem, str);
            }
            JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("linkItem", "linkItem", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(...)");
            throw jsonDataExceptionMissingProperty;
        }
        Constructor<StaticContentFormat.RichLinkFormat> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = StaticContentFormat.RichLinkFormat.class.getDeclaredConstructor(FileAsset.ImageAsset.RichLinkImage.class, LinkItem.class, String.class, Integer.TYPE, Util.DEFAULT_CONSTRUCTOR_MARKER);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        if (linkItem != null) {
            StaticContentFormat.RichLinkFormat richLinkFormatNewInstance = declaredConstructor.newInstance(richLinkImage, linkItem, str, Integer.valueOf(i), null);
            Intrinsics.checkNotNullExpressionValue(richLinkFormatNewInstance, "newInstance(...)");
            return richLinkFormatNewInstance;
        }
        JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("linkItem", "linkItem", reader);
        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(...)");
        throw jsonDataExceptionMissingProperty2;
    }

    public void toJson(@NotNull JsonWriter writer, @Nullable StaticContentFormat.RichLinkFormat value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("image");
        this.nullableRichLinkImageAdapter.toJson(writer, value_.getImage());
        writer.name("linkItem");
        this.linkItemAdapter.toJson(writer, value_.getLinkItem());
        writer.name("text");
        this.nullableStringAdapter.toJson(writer, value_.getText());
        writer.endObject();
    }
}
