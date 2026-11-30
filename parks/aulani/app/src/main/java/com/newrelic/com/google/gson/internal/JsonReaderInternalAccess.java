package com.newrelic.com.google.gson.internal;

import com.newrelic.com.google.gson.stream.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public abstract class JsonReaderInternalAccess {
    public static JsonReaderInternalAccess INSTANCE;

    public abstract void promoteNameToValue(JsonReader jsonReader) throws IOException;
}
