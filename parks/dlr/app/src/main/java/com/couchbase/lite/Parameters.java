package com.couchbase.lite;

import com.couchbase.lite.internal.fleece.FLEncoder;
import com.couchbase.lite.internal.fleece.FLSliceResult;
import com.couchbase.lite.internal.utils.Preconditions;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class Parameters {
    private final Map<String, Object> map;
    private final boolean readonly;

    public Parameters() {
        this(null);
    }

    FLSliceResult encode() throws LiteCoreException {
        FLEncoder managedEncoder = FLEncoder.getManagedEncoder();
        try {
            managedEncoder.setArg(Blob.ENCODER_ARG_QUERY_PARAM, Boolean.TRUE);
            managedEncoder.write(this.map);
            FLSliceResult fLSliceResultFinish2 = managedEncoder.finish2();
            managedEncoder.close();
            return fLSliceResultFinish2;
        } catch (Throwable th) {
            if (managedEncoder != null) {
                try {
                    managedEncoder.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public Object getValue(String str) {
        Preconditions.assertNotNull(str, PassesResourceConstants.AffiliationConstants.NAME);
        return this.map.get(str);
    }

    Parameters readonlyCopy() {
        return new Parameters(this, true);
    }

    public Parameters setArray(String str, Array array) {
        return setValue(str, array);
    }

    public Parameters setBlob(String str, Blob blob) {
        return setValue(str, blob);
    }

    public Parameters setBoolean(String str, boolean z) {
        return setValue(str, Boolean.valueOf(z));
    }

    public Parameters setDate(String str, Date date) {
        return setValue(str, date);
    }

    public Parameters setDictionary(String str, Dictionary dictionary) {
        return setValue(str, dictionary);
    }

    public Parameters setDouble(String str, double d) {
        return setValue(str, Double.valueOf(d));
    }

    public Parameters setFloat(String str, float f) {
        return setValue(str, Float.valueOf(f));
    }

    public Parameters setInt(String str, int i) {
        return setValue(str, Integer.valueOf(i));
    }

    public Parameters setLong(String str, long j) {
        return setValue(str, Long.valueOf(j));
    }

    public Parameters setNumber(String str, Number number) {
        return setValue(str, number);
    }

    public Parameters setString(String str, String str2) {
        return setValue(str, str2);
    }

    public Parameters setValue(String str, Object obj) {
        Preconditions.assertNotNull(str, PassesResourceConstants.AffiliationConstants.NAME);
        if (this.readonly) {
            throw new CouchbaseLiteError("Parameters is readonly mode.");
        }
        this.map.put(str, Fleece.toCBLObject(obj));
        return this;
    }

    public Parameters(Parameters parameters) {
        this(parameters, false);
    }

    private Parameters(Parameters parameters, boolean z) {
        this.map = parameters == null ? new HashMap() : new HashMap(parameters.map);
        this.readonly = z;
    }
}
