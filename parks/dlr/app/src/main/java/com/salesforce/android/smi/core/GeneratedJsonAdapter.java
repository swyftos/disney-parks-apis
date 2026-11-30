package com.salesforce.android.smi.core;

import ah0.a;
import ah0.b;
import com.salesforce.android.smi.multimedia.common.api.extension.MultimediaCoreExtension;
import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.m;
import com.squareup.moshi.s;
import com.squareup.moshi.v;
import java.net.URL;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mk0.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.core.CoreConfigurationJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/salesforce/android/smi/core/CoreConfigurationJsonAdapter;", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/core/CoreConfiguration;", "Lcom/squareup/moshi/v;", "moshi", "<init>", "(Lcom/squareup/moshi/v;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/m;", "reader", "a", "(Lcom/squareup/moshi/m;)Lcom/salesforce/android/smi/core/CoreConfiguration;", "Lcom/squareup/moshi/s;", "writer", "value_", "", "b", "(Lcom/squareup/moshi/s;Lcom/salesforce/android/smi/core/CoreConfiguration;)V", "Lcom/squareup/moshi/m$a;", "Lcom/squareup/moshi/m$a;", "options", "Ljava/net/URL;", "Lcom/squareup/moshi/h;", "uRLAdapter", "c", "stringAdapter", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends h<CoreConfiguration> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final m.a options;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final h<URL> uRLAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final h<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "moshi");
        m.a aVarA = m.a.a(new String[]{"Url", "OrganizationId", "DeveloperName"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        h<URL> hVarF = vVar.f(URL.class, SetsKt.emptySet(), "serviceAPI");
        Intrinsics.checkNotNullExpressionValue(hVarF, "adapter(...)");
        this.uRLAdapter = hVarF;
        h<String> hVarF2 = vVar.f(String.class, SetsKt.emptySet(), "organizationId");
        Intrinsics.checkNotNullExpressionValue(hVarF2, "adapter(...)");
        this.stringAdapter = hVarF2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.j */
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public CoreConfiguration fromJson(@NotNull m reader) throws j {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.n();
        URL url = null;
        String str = null;
        String str2 = null;
        while (reader.D()) {
            int iK0 = reader.k0(this.options);
            if (iK0 == -1) {
                reader.r0();
                reader.v0();
            } else if (iK0 == 0) {
                url = (URL) this.uRLAdapter.fromJson(reader);
                if (url == null) {
                    j jVarX = c.x("serviceAPI", "Url", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarX, "unexpectedNull(...)");
                    throw jVarX;
                }
            } else if (iK0 == 1) {
                str = (String) this.stringAdapter.fromJson(reader);
                if (str == null) {
                    j jVarX2 = c.x("organizationId", "OrganizationId", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarX2, "unexpectedNull(...)");
                    throw jVarX2;
                }
            } else if (iK0 == 2 && (str2 = (String) this.stringAdapter.fromJson(reader)) == null) {
                j jVarX3 = c.x("developerName", "DeveloperName", reader);
                Intrinsics.checkNotNullExpressionValue(jVarX3, "unexpectedNull(...)");
                throw jVarX3;
            }
        }
        reader.u();
        if (url == null) {
            j jVarO = c.o("serviceAPI", "Url", reader);
            Intrinsics.checkNotNullExpressionValue(jVarO, "missingProperty(...)");
            throw jVarO;
        }
        if (str == null) {
            j jVarO2 = c.o("organizationId", "OrganizationId", reader);
            Intrinsics.checkNotNullExpressionValue(jVarO2, "missingProperty(...)");
            throw jVarO2;
        }
        if (str2 != null) {
            return new CoreConfiguration(url, str, str2, false, (Map) null, (MultimediaCoreExtension) null, (b) null, (a) null, 248, (DefaultConstructorMarker) null);
        }
        j jVarO3 = c.o("developerName", "DeveloperName", reader);
        Intrinsics.checkNotNullExpressionValue(jVarO3, "missingProperty(...)");
        throw jVarO3;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull s writer, @Nullable CoreConfiguration value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.q();
        writer.Q("Url");
        this.uRLAdapter.toJson(writer, value_.getServiceAPI());
        writer.Q("OrganizationId");
        this.stringAdapter.toJson(writer, value_.getOrganizationId());
        writer.Q("DeveloperName");
        this.stringAdapter.toJson(writer, value_.getDeveloperName());
        writer.H();
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(39);
        sb.append("GeneratedJsonAdapter(");
        sb.append("CoreConfiguration");
        sb.append(')');
        return sb.toString();
    }
}
