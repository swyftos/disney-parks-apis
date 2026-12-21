package io.realm.exceptions;

import io.realm.internal.Keep;
import java.util.Locale;
import p314y0.e;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Keep
public class RealmFileException extends RuntimeException {
    private final Kind kind;

    @Keep
    public enum Kind {
        ACCESS_ERROR,
        BAD_HISTORY,
        PERMISSION_DENIED,
        EXISTS,
        NOT_FOUND,
        INCOMPATIBLE_LOCK_FILE,
        FORMAT_UPGRADE_REQUIRED,
        INCOMPATIBLE_SYNC_FILE;

        static Kind getKind(byte b10) {
            switch (b10) {
                case 0:
                    return ACCESS_ERROR;
                case 1:
                    return BAD_HISTORY;
                case 2:
                    return PERMISSION_DENIED;
                case 3:
                    return EXISTS;
                case 4:
                    return NOT_FOUND;
                case 5:
                    return INCOMPATIBLE_LOCK_FILE;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    return FORMAT_UPGRADE_REQUIRED;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    return INCOMPATIBLE_SYNC_FILE;
                default:
                    throw new RuntimeException("Unknown value for RealmFileException kind.");
            }
        }
    }

    public RealmFileException(byte b10, String str) {
        super(str);
        this.kind = Kind.getKind(b10);
    }

    public Kind getKind() {
        return this.kind;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return String.format(Locale.US, "%s Kind: %s.", super.toString(), this.kind);
    }

    public RealmFileException(Kind kind, String str) {
        super(str);
        this.kind = kind;
    }

    public RealmFileException(Kind kind, Throwable th) {
        super(th);
        this.kind = kind;
    }

    public RealmFileException(Kind kind, String str, Throwable th) {
        super(str, th);
        this.kind = kind;
    }
}
