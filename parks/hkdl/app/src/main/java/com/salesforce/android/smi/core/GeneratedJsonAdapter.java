package com.salesforce.android.smi.core;

import com.salesforce.android.smi.multimedia.common.api.extension.MultimediaCoreExtension;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import com.squareup.moshi.q;
import java.lang.reflect.Constructor;
import java.net.URL;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rh0.b;
import tk0.a;

/* JADX INFO: renamed from: com.salesforce.android.smi.core.CoreConfigurationJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/salesforce/android/smi/core/CoreConfigurationJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/core/CoreConfiguration;", "Lcom/squareup/moshi/q;", "moshi", "<init>", "(Lcom/squareup/moshi/q;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/i;", "reader", "fromJson", "(Lcom/squareup/moshi/i;)Lcom/salesforce/android/smi/core/CoreConfiguration;", "Lcom/squareup/moshi/o;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/o;Lcom/salesforce/android/smi/core/CoreConfiguration;)V", "Lcom/squareup/moshi/i$a;", "options", "Lcom/squareup/moshi/i$a;", "Ljava/net/URL;", "uRLAdapter", "Lcom/squareup/moshi/JsonAdapter;", "stringAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<CoreConfiguration> {
    private volatile Constructor<CoreConfiguration> constructorRef;
    private final i.a options;
    private final JsonAdapter<String> stringAdapter;
    private final JsonAdapter<URL> uRLAdapter;

    public GeneratedJsonAdapter(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "moshi");
        i.a aVarA = i.a.a(new String[]{"Url", "OrganizationId", "DeveloperName"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        JsonAdapter<URL> jsonAdapterF = qVar.f(URL.class, SetsKt.emptySet(), "serviceAPI");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF, "adapter(...)");
        this.uRLAdapter = jsonAdapterF;
        JsonAdapter<String> jsonAdapterF2 = qVar.f(String.class, SetsKt.emptySet(), "organizationId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF2, "adapter(...)");
        this.stringAdapter = jsonAdapterF2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(39);
        sb.append("GeneratedJsonAdapter(");
        sb.append("CoreConfiguration");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.f */
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public CoreConfiguration m41fromJson(i reader) throws f {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.b();
        URL url = null;
        String str = null;
        String str2 = null;
        while (reader.l()) {
            int iX = reader.X(this.options);
            if (iX == -1) {
                reader.i0();
                reader.j0();
            } else if (iX == 0) {
                url = (URL) this.uRLAdapter.fromJson(reader);
                if (url == null) {
                    f fVarX = a.x("serviceAPI", "Url", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX, "unexpectedNull(...)");
                    throw fVarX;
                }
            } else if (iX == 1) {
                str = (String) this.stringAdapter.fromJson(reader);
                if (str == null) {
                    f fVarX2 = a.x("organizationId", "OrganizationId", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX2, "unexpectedNull(...)");
                    throw fVarX2;
                }
            } else if (iX == 2 && (str2 = (String) this.stringAdapter.fromJson(reader)) == null) {
                f fVarX3 = a.x("developerName", "DeveloperName", reader);
                Intrinsics.checkNotNullExpressionValue(fVarX3, "unexpectedNull(...)");
                throw fVarX3;
            }
        }
        reader.i();
        if (url == null) {
            f fVarO = a.o("serviceAPI", "Url", reader);
            Intrinsics.checkNotNullExpressionValue(fVarO, "missingProperty(...)");
            throw fVarO;
        }
        if (str == null) {
            f fVarO2 = a.o("organizationId", "OrganizationId", reader);
            Intrinsics.checkNotNullExpressionValue(fVarO2, "missingProperty(...)");
            throw fVarO2;
        }
        if (str2 != null) {
            return new CoreConfiguration(url, str, str2, false, (Map) null, (MultimediaCoreExtension) null, (b) null, (rh0.a) null, 248, (DefaultConstructorMarker) null);
        }
        f fVarO3 = a.o("developerName", "DeveloperName", reader);
        Intrinsics.checkNotNullExpressionValue(fVarO3, "missingProperty(...)");
        throw fVarO3;
    }

    public void toJson(o writer, CoreConfiguration value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.B("Url");
        this.uRLAdapter.toJson(writer, value_.getServiceAPI());
        writer.B("OrganizationId");
        this.stringAdapter.toJson(writer, value_.getOrganizationId());
        writer.B("DeveloperName");
        this.stringAdapter.toJson(writer, value_.getDeveloperName());
        writer.q();
    }
}
