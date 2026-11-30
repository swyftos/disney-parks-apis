package com.disney.wdpro.facility.flex.deserializer;

import com.disney.wdpro.eservices_ui.key.utils.KeyAnalyticsUtilsKt;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/facility/flex/deserializer/ColorDeserializer;", "Lcom/fasterxml/jackson/databind/JsonDeserializer;", "", "<init>", "()V", "deserialize", "jp", "Lcom/fasterxml/jackson/core/JsonParser;", "ctxt", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColorDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorDeserializer.kt\ncom/disney/wdpro/facility/flex/deserializer/ColorDeserializer\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,48:1\n1321#2,2:49\n*S KotlinDebug\n*F\n+ 1 ColorDeserializer.kt\ncom/disney/wdpro/facility/flex/deserializer/ColorDeserializer\n*L\n28#1:49,2\n*E\n"})
public final class ColorDeserializer extends JsonDeserializer<String> {
    @NotNull
    public String deserialize(@Nullable JsonParser jp, @Nullable DeserializationContext ctxt) {
        Object obj;
        ObjectCodec codec;
        try {
            Result.Companion companion = Result.Companion;
            JsonNode jsonNode = (jp == null || (codec = jp.getCodec()) == null) ? null : (JsonNode) codec.readTree(jp);
            String strAsText = jsonNode != null ? jsonNode.asText() : null;
            Regex regex = new Regex("([A-Fa-f0-9]{6,8})");
            StringBuilder sb = new StringBuilder();
            if (strAsText == null) {
                strAsText = "";
            }
            Iterator it = Regex.findAll$default(regex, strAsText, 0, 2, (Object) null).iterator();
            while (it.hasNext()) {
                StringsKt.append(sb, new String[]{ColorDeserializerKt.rgbaToARGB(((MatchResult) it.next()).getValue()), KeyAnalyticsUtilsKt.AFFILIATIONS_SEPARATOR});
            }
            obj = Result.constructor-impl(StringsKt.removeSuffix(sb.toString(), KeyAnalyticsUtilsKt.AFFILIATIONS_SEPARATOR));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        String str = (String) (Result.isFailure-impl(obj) ? null : obj);
        return str == null ? "" : str;
    }
}
