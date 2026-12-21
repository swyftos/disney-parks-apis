package apptentive.com.android.feedback.payload;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.encryption.EncryptionKey;
import apptentive.com.android.encryption.EncryptionNoOp;
import apptentive.com.android.feedback.conversation.ConversationCredentialProvider;
import apptentive.com.android.feedback.platform.DefaultStateMachine;
import apptentive.com.android.feedback.platform.SDKState;
import apptentive.com.android.feedback.utils.FileUtil;
import apptentive.com.android.feedback.utils.RosterUtilsKt;
import apptentive.com.android.network.HttpMethod;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import apptentive.com.android.util.StringUtilsKt;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayloadSQLiteHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 /2\u00020\u0001:\u0001/B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\r\u0010\u000f\u001a\u00020\fH\u0000¢\u0006\u0002\b\u0010J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\b\u0013J\u0018\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u0005H\u0002J\u000e\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0018J\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J \u0010\u001e\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0016J\u0010\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$H\u0002J\u0013\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0&H\u0000¢\u0006\u0002\b'J\u0015\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020*H\u0000¢\u0006\u0002\b+J\u001d\u0010,\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u0018H\u0001¢\u0006\u0002\b.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u00060"}, d2 = {"Lapptentive/com/android/feedback/payload/PayloadSQLiteHelper;", "Landroid/database/sqlite/SQLiteOpenHelper;", "context", "Landroid/content/Context;", "encryption", "Lapptentive/com/android/encryption/Encryption;", "(Landroid/content/Context;Lapptentive/com/android/encryption/Encryption;)V", "getContext", "()Landroid/content/Context;", "getEncryption", "()Lapptentive/com/android/encryption/Encryption;", "addPayload", "", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "Lapptentive/com/android/feedback/payload/PayloadData;", "deleteAllCachedPayloads", "deleteAllCachedPayloads$apptentive_feedback_release", "deleteDatabase", "", "deleteDatabase$apptentive_feedback_release", "deletePayload", "db", "Landroid/database/sqlite/SQLiteDatabase;", "nonce", "", "determineEncryption", "invalidateCredential", "tag", "nextUnsentPayload", "onCreate", "onUpgrade", "oldVersion", "", "newVersion", "readPayload", "cursor", "Landroid/database/Cursor;", "readPayloads", "", "readPayloads$apptentive_feedback_release", "updateCredential", "credentialProvider", "Lapptentive/com/android/feedback/conversation/ConversationCredentialProvider;", "updateCredential$apptentive_feedback_release", "updatePayload", "payloadType", "updatePayload$apptentive_feedback_release", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class PayloadSQLiteHelper extends SQLiteOpenHelper {
    private static final Column COL_CONVERSATION_ID;
    private static final Column COL_ENCRYPTED;
    private static final Column COL_MEDIA_TYPE;
    private static final Column COL_METHOD;
    private static final Column COL_NONCE;
    private static final Column COL_PATH;
    private static final Column COL_PAYLOAD_DATA;
    private static final Column COL_PAYLOAD_DATA_FILE;
    private static final Column COL_PRIMARY_KEY;
    private static final Column COL_TAG;
    private static final Column COL_TOKEN;
    private static final Column COL_TYPE;
    private static final String DATABASE_NAME = "payloads.db";
    private static final int DATABASE_VERSION = 3;
    private static final String SQL_QUERY_CREATE_TABLE;
    private static final String SQL_QUERY_DROP_TABLE = "DROP TABLE IF EXISTS payloads";
    public static final String TABLE_NAME = "payloads";
    private final Context context;
    private final Encryption encryption;

    public final Context getContext() {
        return this.context;
    }

    public final Encryption getEncryption() {
        return this.encryption;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayloadSQLiteHelper(Context context, Encryption encryption) {
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 3);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(encryption, "encryption");
        this.context = context;
        this.encryption = encryption;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        String str = SQL_QUERY_CREATE_TABLE;
        if (db == null) {
            db.execSQL(str);
        } else {
            SQLiteInstrumentation.execSQL(db, str);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Intrinsics.checkNotNullParameter(db, "db");
        if (db == null) {
            db.execSQL(SQL_QUERY_DROP_TABLE);
        } else {
            SQLiteInstrumentation.execSQL(db, SQL_QUERY_DROP_TABLE);
        }
        onCreate(db);
    }

    public final void addPayload(PayloadData payload) throws IOException {
        String strGenerateCacheFilePathFromNonceOrPrefix;
        Intrinsics.checkNotNullParameter(payload, AssuranceConstants.AssuranceEventKeys.PAYLOAD);
        Log.v(LogTags.INSTANCE.getPAYLOADS(), "Saving payload body to: " + getWritableDatabase().getPath());
        if (!(payload.getSidecarData().getData().length == 0)) {
            byte[] bArrEncrypt = determineEncryption().encrypt(payload.getSidecarData().getData());
            FileUtil fileUtil = FileUtil.INSTANCE;
            strGenerateCacheFilePathFromNonceOrPrefix = fileUtil.generateCacheFilePathFromNonceOrPrefix(this.context, payload.getNonce(), "apptentive-message-payload");
            fileUtil.writeFileData(strGenerateCacheFilePathFromNonceOrPrefix, bArrEncrypt);
        } else {
            strGenerateCacheFilePathFromNonceOrPrefix = "";
        }
        ContentValues contentValues = new ContentValues();
        PayloadSQLiteHelperKt.put(contentValues, COL_NONCE, payload.getNonce());
        PayloadSQLiteHelperKt.put(contentValues, COL_TYPE, payload.getType().toString());
        PayloadSQLiteHelperKt.put(contentValues, COL_PATH, payload.getPath());
        PayloadSQLiteHelperKt.put(contentValues, COL_METHOD, payload.getMethod().toString());
        PayloadSQLiteHelperKt.put(contentValues, COL_MEDIA_TYPE, String.valueOf(payload.getMediaType()));
        PayloadSQLiteHelperKt.put(contentValues, COL_PAYLOAD_DATA, determineEncryption().encrypt(payload.getData()));
        PayloadSQLiteHelperKt.put(contentValues, COL_PAYLOAD_DATA_FILE, strGenerateCacheFilePathFromNonceOrPrefix);
        PayloadSQLiteHelperKt.put(contentValues, COL_TAG, payload.getTag());
        String token = payload.getToken();
        if (token != null) {
            if (!StringUtilsKt.isNotNullOrEmpty(token)) {
                token = null;
            }
            if (token != null) {
                PayloadSQLiteHelperKt.put(contentValues, COL_TOKEN, token);
            }
        }
        String conversationId = payload.getConversationId();
        if (conversationId != null) {
            if (!StringUtilsKt.isNotNullOrEmpty(conversationId)) {
                conversationId = null;
            }
            if (conversationId != null) {
                PayloadSQLiteHelperKt.put(contentValues, COL_CONVERSATION_ID, conversationId);
            }
        }
        PayloadSQLiteHelperKt.put(contentValues, COL_ENCRYPTED, payload.isEncrypted() ? 1 : 0);
        try {
            synchronized (this) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                try {
                    if ((writableDatabase == null ? writableDatabase.insert(TABLE_NAME, null, contentValues) : SQLiteInstrumentation.insert(writableDatabase, TABLE_NAME, (String) null, contentValues)) == -1) {
                        throw new RuntimeException("Unable to add payload: " + payload);
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(writableDatabase, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(writableDatabase, th);
                        throw th2;
                    }
                }
            }
        } catch (Exception e) {
            Log.e(LogTags.INSTANCE.getPAYLOADS(), "Error writing to database", e);
        }
    }

    public final boolean deletePayload(String nonce) {
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        synchronized (this) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            try {
                Intrinsics.checkNotNullExpressionValue(writableDatabase, "db");
                deletePayload(writableDatabase, nonce);
                CloseableKt.closeFinally(writableDatabase, (Throwable) null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(writableDatabase, th);
                    throw th2;
                }
            }
        }
        return false;
    }

    public final PayloadData nextUnsentPayload() {
        synchronized (this) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            while (true) {
                try {
                    Intrinsics.checkNotNullExpressionValue(writableDatabase, "db");
                    Cursor cursorSelect$default = PayloadSQLiteHelperKt.select$default(writableDatabase, TABLE_NAME, COL_TOKEN + " IS NOT NULL", null, COL_PRIMARY_KEY, 1, 4, null);
                    try {
                        if (cursorSelect$default.moveToFirst()) {
                            try {
                                PayloadData payload = readPayload(cursorSelect$default);
                                CloseableKt.closeFinally(cursorSelect$default, (Throwable) null);
                                CloseableKt.closeFinally(writableDatabase, (Throwable) null);
                                return payload;
                            } catch (Exception e) {
                                String string = PayloadSQLiteHelperKt.getString(cursorSelect$default, COL_NONCE);
                                Log.e(LogTags.INSTANCE.getPAYLOADS(), "Exception reading payload. Unable to send. Deleting.", e);
                                Intrinsics.checkNotNullExpressionValue(string, "nonce");
                                deletePayload(writableDatabase, string);
                                CloseableKt.closeFinally(cursorSelect$default, (Throwable) null);
                            }
                        } else {
                            CloseableKt.closeFinally(cursorSelect$default, (Throwable) null);
                            CloseableKt.closeFinally(writableDatabase, (Throwable) null);
                            return null;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(cursorSelect$default, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(writableDatabase, th3);
                    throw th4;
                }
            }
        }
    }

    private final Encryption determineEncryption() {
        DefaultStateMachine defaultStateMachine = DefaultStateMachine.INSTANCE;
        if (defaultStateMachine.getState() == SDKState.LOGGED_IN || defaultStateMachine.getState() == SDKState.LOGGED_OUT) {
            return new EncryptionNoOp();
        }
        return this.encryption;
    }

    private final boolean deletePayload(SQLiteDatabase db, String nonce) {
        return PayloadSQLiteHelperKt.delete(db, TABLE_NAME, COL_NONCE, nonce) > 0;
    }

    public final boolean updateCredential$apptentive_feedback_release(ConversationCredentialProvider credentialProvider) {
        Intrinsics.checkNotNullParameter(credentialProvider, "credentialProvider");
        String conversationToken = credentialProvider.getConversationToken();
        String conversationId = credentialProvider.getConversationId();
        String conversationPath = credentialProvider.getConversationPath();
        EncryptionKey payloadEncryptionKey = credentialProvider.getPayloadEncryptionKey();
        if (conversationToken != null && conversationId != null) {
            synchronized (this) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                try {
                    Log.d(LogTags.INSTANCE.getPAYLOADS(), "Updating credentials for payloads with tag " + conversationPath);
                    Intrinsics.checkNotNullExpressionValue(writableDatabase, "db");
                    Cursor cursorSelect$default = PayloadSQLiteHelperKt.select$default(writableDatabase, TABLE_NAME, COL_TAG + " = ?", new String[]{conversationPath}, COL_PRIMARY_KEY, null, 16, null);
                    while (cursorSelect$default.moveToNext()) {
                        try {
                            PayloadData payload = readPayload(cursorSelect$default);
                            ContentValues contentValues = new ContentValues();
                            PayloadSQLiteHelperKt.put(contentValues, COL_CONVERSATION_ID, conversationId);
                            if (!payload.isEncrypted()) {
                                PayloadSQLiteHelperKt.put(contentValues, COL_TOKEN, conversationToken);
                            } else if (RosterUtilsKt.isMarshmallowOrGreater() && payloadEncryptionKey != null) {
                                byte[] bArrEncrypt = determineEncryption().encrypt(EncryptedPayloadTokenUpdater.INSTANCE.updateEmbeddedToken(conversationToken, payloadEncryptionKey, payload.getType(), payload.getMediaType(), payload.getData()));
                                if (!StringUtilsKt.isNotNullOrEmpty(payload.getSidecarData().getDataFilePath())) {
                                    PayloadSQLiteHelperKt.put(contentValues, COL_PAYLOAD_DATA, bArrEncrypt);
                                } else {
                                    FileUtil.INSTANCE.writeFileData(payload.getSidecarData().getDataFilePath(), bArrEncrypt);
                                }
                                PayloadSQLiteHelperKt.put(contentValues, COL_TOKEN, "embedded");
                            } else {
                                Log.w(LogTags.INSTANCE.getPAYLOADS(), "Invalid encrypted payload when updating token.");
                            }
                            Log.d(LogTags.INSTANCE.getPAYLOADS(), "Updating credential for payload " + payload.getNonce() + " with tag " + conversationPath + ", conversationId " + conversationId);
                            StringBuilder sb = new StringBuilder();
                            sb.append(COL_NONCE);
                            sb.append(" = ?");
                            String string = sb.toString();
                            String[] strArr = {payload.getNonce()};
                            if (writableDatabase == null) {
                                writableDatabase.update(TABLE_NAME, contentValues, string, strArr);
                            } else {
                                SQLiteInstrumentation.update(writableDatabase, TABLE_NAME, contentValues, string, strArr);
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(cursorSelect$default, th);
                                throw th2;
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursorSelect$default, (Throwable) null);
                    CloseableKt.closeFinally(writableDatabase, (Throwable) null);
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(writableDatabase, th3);
                        throw th4;
                    }
                }
            }
            return true;
        }
        Log.w(LogTags.INSTANCE.getPAYLOADS(), "Attempting to update payloads with invalid credentials.");
        return false;
    }

    public final void invalidateCredential(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.putNull(COL_TOKEN.toString());
            String str = COL_TAG + " = ?";
            String[] strArr = {tag};
            if (writableDatabase == null) {
                writableDatabase.update(TABLE_NAME, contentValues, str, strArr);
            } else {
                SQLiteInstrumentation.update(writableDatabase, TABLE_NAME, contentValues, str, strArr);
            }
            CloseableKt.closeFinally(writableDatabase, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(writableDatabase, th);
                throw th2;
            }
        }
    }

    public final void deleteAllCachedPayloads$apptentive_feedback_release() {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            if (writableDatabase == null) {
                writableDatabase.execSQL("delete from payloads");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "delete from payloads");
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(writableDatabase, (Throwable) null);
            Log.w(LogTags.INSTANCE.getCRYPTOGRAPHY(), "Payload cache is deleted to support the new encryption setting");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(writableDatabase, th);
                throw th2;
            }
        }
    }

    public final List<PayloadData> readPayloads$apptentive_feedback_release() {
        ArrayList arrayList;
        synchronized (this) {
            SQLiteDatabase readableDatabase = getReadableDatabase();
            try {
                Intrinsics.checkNotNullExpressionValue(readableDatabase, "db");
                Cursor cursorSelect$default = PayloadSQLiteHelperKt.select$default(readableDatabase, TABLE_NAME, null, null, COL_PRIMARY_KEY, null, 22, null);
                try {
                    arrayList = new ArrayList();
                    while (cursorSelect$default.moveToNext()) {
                        arrayList.add(readPayload(cursorSelect$default));
                    }
                    CloseableKt.closeFinally(cursorSelect$default, (Throwable) null);
                    CloseableKt.closeFinally(readableDatabase, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursorSelect$default, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(readableDatabase, th3);
                    throw th4;
                }
            }
        }
        return arrayList;
    }

    private final PayloadData readPayload(Cursor cursor) throws IOException {
        Encryption encryptionDetermineEncryption = determineEncryption();
        byte[] blob = PayloadSQLiteHelperKt.getBlob(cursor, COL_PAYLOAD_DATA);
        Intrinsics.checkNotNullExpressionValue(blob, "cursor.getBlob(COL_PAYLOAD_DATA)");
        byte[] bArrDecrypt = encryptionDetermineEncryption.decrypt(blob);
        String string = PayloadSQLiteHelperKt.getString(cursor, COL_PAYLOAD_DATA_FILE);
        if (bArrDecrypt.length == 0) {
            Encryption encryptionDetermineEncryption2 = determineEncryption();
            FileUtil fileUtil = FileUtil.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(string, "dataPath");
            bArrDecrypt = encryptionDetermineEncryption2.decrypt(fileUtil.readFileData(string));
        }
        byte[] bArr = bArrDecrypt;
        String string2 = PayloadSQLiteHelperKt.getString(cursor, COL_NONCE);
        PayloadType.Companion companion = PayloadType.INSTANCE;
        String string3 = PayloadSQLiteHelperKt.getString(cursor, COL_TYPE);
        Intrinsics.checkNotNullExpressionValue(string3, "cursor.getString(COL_TYPE)");
        PayloadType payloadType = companion.parse(string3);
        String string4 = PayloadSQLiteHelperKt.getString(cursor, COL_TAG);
        String string5 = PayloadSQLiteHelperKt.getString(cursor, COL_TOKEN);
        String string6 = PayloadSQLiteHelperKt.getString(cursor, COL_CONVERSATION_ID);
        boolean z = PayloadSQLiteHelperKt.getInt(cursor, COL_ENCRYPTED) == 1;
        String string7 = PayloadSQLiteHelperKt.getString(cursor, COL_PATH);
        String string8 = PayloadSQLiteHelperKt.getString(cursor, COL_METHOD);
        Intrinsics.checkNotNullExpressionValue(string8, "cursor.getString(COL_METHOD)");
        HttpMethod httpMethodValueOf = HttpMethod.valueOf(string8);
        MediaType.Companion companion2 = MediaType.INSTANCE;
        String string9 = PayloadSQLiteHelperKt.getString(cursor, COL_MEDIA_TYPE);
        Intrinsics.checkNotNullExpressionValue(string9, "cursor.getString(COL_MEDIA_TYPE)");
        MediaType mediaType = companion2.parse(string9);
        Intrinsics.checkNotNullExpressionValue(string, "dataPath");
        SidecarData sidecarData = new SidecarData(null, string, 1, null);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(COL_NONCE)");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(COL_TAG)");
        Intrinsics.checkNotNullExpressionValue(string7, "getString(COL_PATH)");
        return new PayloadData(string2, string4, string5, string6, z, payloadType, string7, httpMethodValueOf, mediaType, bArr, sidecarData);
    }

    public final boolean deleteDatabase$apptentive_feedback_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getDatabasePath(DATABASE_NAME).delete();
    }

    public final void updatePayload$apptentive_feedback_release(String nonce, String payloadType) {
        int iUpdate;
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(payloadType, "payloadType");
        synchronized (this) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            try {
                ContentValues contentValues = new ContentValues();
                PayloadSQLiteHelperKt.put(contentValues, COL_TYPE, payloadType);
                String str = COL_NONCE + " = ?";
                String[] strArr = {nonce};
                if (writableDatabase == null) {
                    iUpdate = writableDatabase.update(TABLE_NAME, contentValues, str, strArr);
                } else {
                    iUpdate = SQLiteInstrumentation.update(writableDatabase, TABLE_NAME, contentValues, str, strArr);
                }
                if (iUpdate == -1) {
                    throw new RuntimeException("Unable to update payload");
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(writableDatabase, (Throwable) null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(writableDatabase, th);
                    throw th2;
                }
            }
        }
    }

    static {
        Column column = new Column(0, "_ID");
        COL_PRIMARY_KEY = column;
        Column column2 = new Column(1, "nonce");
        COL_NONCE = column2;
        Column column3 = new Column(2, "payload_type");
        COL_TYPE = column3;
        Column column4 = new Column(3, "path");
        COL_PATH = column4;
        Column column5 = new Column(4, "method");
        COL_METHOD = column5;
        Column column6 = new Column(5, "media_type");
        COL_MEDIA_TYPE = column6;
        Column column7 = new Column(6, "data");
        COL_PAYLOAD_DATA = column7;
        Column column8 = new Column(7, "data_file");
        COL_PAYLOAD_DATA_FILE = column8;
        Column column9 = new Column(8, "tag");
        COL_TAG = column9;
        Column column10 = new Column(9, "token");
        COL_TOKEN = column10;
        Column column11 = new Column(10, "conversation_id");
        COL_CONVERSATION_ID = column11;
        Column column12 = new Column(11, "encrypted");
        COL_ENCRYPTED = column12;
        SQL_QUERY_CREATE_TABLE = "CREATE TABLE payloads (" + column + " INTEGER PRIMARY KEY, " + column2 + " TEXT, " + column3 + " TEXT, " + column4 + " TEXT, " + column5 + " TEXT, " + column6 + " TEXT, " + column7 + " BLOB, " + column8 + " TEXT," + column9 + " TEXT," + column10 + " TEXT," + column11 + " TEXT," + column12 + " INTEGER)";
    }
}
