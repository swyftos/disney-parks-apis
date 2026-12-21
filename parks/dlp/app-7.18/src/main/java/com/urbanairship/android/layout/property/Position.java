package com.urbanairship.android.layout.property;

import androidx.annotation.NonNull;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class Position {

    @NonNull
    public static final Position CENTER = new Position(HorizontalPosition.CENTER, VerticalPosition.CENTER);
    private final HorizontalPosition horizontal;
    private final VerticalPosition vertical;

    public Position(@NonNull HorizontalPosition horizontalPosition, @NonNull VerticalPosition verticalPosition) {
        this.horizontal = horizontalPosition;
        this.vertical = verticalPosition;
    }

    @NonNull
    public static Position fromJson(@NonNull JsonMap jsonMap) throws JsonException {
        return new Position(HorizontalPosition.from(jsonMap.opt("horizontal").optString()), VerticalPosition.from(jsonMap.opt("vertical").optString()));
    }

    @NonNull
    public HorizontalPosition getHorizontal() {
        return this.horizontal;
    }

    @NonNull
    public VerticalPosition getVertical() {
        return this.vertical;
    }

    public int getGravity() {
        return this.vertical.getGravity() | this.horizontal.getGravity() | 17;
    }
}
