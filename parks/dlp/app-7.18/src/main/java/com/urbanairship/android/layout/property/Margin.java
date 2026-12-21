package com.urbanairship.android.layout.property;

import androidx.annotation.NonNull;
import com.urbanairship.json.JsonMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class Margin {
    public static Margin NONE = new Margin(0, 0, 0, 0);
    private final int bottom;
    private final int end;
    private final int start;
    private final int top;

    public Margin(int i, int i2, int i3, int i4) {
        this.top = i;
        this.bottom = i2;
        this.start = i3;
        this.end = i4;
    }

    @NonNull
    public static Margin fromJson(@NonNull JsonMap jsonMap) {
        return new Margin(jsonMap.opt("top").getInt(0), jsonMap.opt("bottom").getInt(0), jsonMap.opt("start").getInt(0), jsonMap.opt("end").getInt(0));
    }

    public int getTop() {
        return this.top;
    }

    public int getBottom() {
        return this.bottom;
    }

    public int getStart() {
        return this.start;
    }

    public int getEnd() {
        return this.end;
    }
}
