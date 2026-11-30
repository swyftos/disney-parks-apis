package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import android.annotation.SuppressLint;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0017¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetailsDateDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Ljava/util/Date;", "<init>", "()V", "deserialize", "jsonElement", "Lcom/google/gson/JsonElement;", "typeOF", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoomCheckInDetailsDateDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomCheckInDetailsDateDeserializer.kt\ncom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetailsDateDeserializer\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,51:1\n13805#2,2:52\n*S KotlinDebug\n*F\n+ 1 RoomCheckInDetailsDateDeserializer.kt\ncom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetailsDateDeserializer\n*L\n30#1:52,2\n*E\n"})
public final class RoomCheckInDetailsDateDeserializer implements JsonDeserializer<Date> {
    public static final int $stable = 0;

    @NotNull
    private static final String[] DATE_FORMATS = {"yyyy-MM-dd'T'HH:mm:ss"};

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    @SuppressLint({"SimpleDateFormat"})
    @NotNull
    public Date deserialize(@NotNull JsonElement jsonElement, @NotNull Type typeOF, @NotNull JsonDeserializationContext context) throws JsonParseException {
        Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
        Intrinsics.checkNotNullParameter(typeOF, "typeOF");
        Intrinsics.checkNotNullParameter(context, "context");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat();
        ParsePosition parsePosition = new ParsePosition(0);
        String asString = jsonElement.getAsString();
        for (String str : DATE_FORMATS) {
            simpleDateFormat.applyPattern(str);
            parsePosition.setIndex(0);
            Date date = simpleDateFormat.parse(asString, parsePosition);
            if (date != null && parsePosition.getIndex() == asString.length()) {
                return date;
            }
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = Arrays.toString(DATE_FORMATS);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String str2 = String.format("Unparseable date: \"%s\". Supported formats: %s", Arrays.copyOf(new Object[]{asString, string}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        throw new JsonParseException(str2);
    }
}
