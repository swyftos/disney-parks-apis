package com.assaabloy.mobilekeys.api;

import com.assaabloy.seos.access.apdu.StatusWord;
import java.util.HashMap;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.assaabloy.mobilekeys.api.ReaderConnectionInfoType, still in use, count: 1, list:
  (r0v1 com.assaabloy.mobilekeys.api.ReaderConnectionInfoType) from 0x0107: INVOKE 
  (r13v11 java.util.HashMap)
  (wrap com.assaabloy.seos.access.apdu.StatusWord:0x0105: SGET  A[WRAPPED] com.assaabloy.seos.access.apdu.StatusWord.NO_ERROR com.assaabloy.seos.access.apdu.StatusWord)
  (r0v1 com.assaabloy.mobilekeys.api.ReaderConnectionInfoType)
 INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class ReaderConnectionInfoType {
    INFO_NO_INFO,
    INFO_NO_ERROR,
    INFO_APPLET_SELECT_FAILED,
    INFO_BYTES_REMAINING,
    INFO_CLA_NOT_SUPPORTED,
    INFO_COMMAND_NOT_ALLOWED,
    INFO_CONDITIONS_NOT_SATISFIED,
    INFO_CORRECT_LENGTH,
    INFO_DATA_INVALID,
    INFO_SECURE_MESSAGING_DATA_INCORRECT,
    INFO_FILE_FULL,
    INFO_FILE_INVALID,
    INFO_FILE_NOT_FOUND,
    INFO_FUNCTION_NOT_SUPPORTED,
    INFO_INCORRECT_PARAMETERS_P1P2,
    INFO_INS_NOT_SUPPORTED,
    INFO_RECORD_NOT_FOUND,
    INFO_SECURITY_STATUS_NOT_SATISFIED,
    INFO_UNKNOWN,
    INFO_WRONG_DATA,
    INFO_WRONG_LENGTH,
    INFO_WRONG_PARAMETERS_P1P2;

    private static final Map<StatusWord, ReaderConnectionInfoType> statusWordMap;

    static {
        HashMap map = new HashMap();
        statusWordMap = map;
        map.put(StatusWord.NO_ERROR, new ReaderConnectionInfoType());
        map.put(StatusWord.APPLET_SELECT_FAILED, new ReaderConnectionInfoType());
        map.put(StatusWord.BYTES_REMAINING, new ReaderConnectionInfoType());
        map.put(StatusWord.CLA_NOT_SUPPORTED, new ReaderConnectionInfoType());
        map.put(StatusWord.COMMAND_NOT_ALLOWED, new ReaderConnectionInfoType());
        map.put(StatusWord.CONDITIONS_NOT_SATISFIED, new ReaderConnectionInfoType());
        map.put(StatusWord.CORRECT_LENGTH, new ReaderConnectionInfoType());
        map.put(StatusWord.DATA_INVALID, new ReaderConnectionInfoType());
        map.put(StatusWord.SECURE_MESSAGING_INCORRECT, new ReaderConnectionInfoType());
        map.put(StatusWord.FILE_FULL, new ReaderConnectionInfoType());
        map.put(StatusWord.FILE_INVALID, new ReaderConnectionInfoType());
        map.put(StatusWord.FILE_NOT_FOUND, new ReaderConnectionInfoType());
        map.put(StatusWord.FUNC_NOT_SUPPORTED, new ReaderConnectionInfoType());
        map.put(StatusWord.INCORRECT_P1P2, new ReaderConnectionInfoType());
        map.put(StatusWord.INS_NOT_SUPPORTED, new ReaderConnectionInfoType());
        map.put(StatusWord.RECORD_NOT_FOUND, new ReaderConnectionInfoType());
        map.put(StatusWord.SECURITY_STATUS_NOT_SATISFIED, new ReaderConnectionInfoType());
        map.put(StatusWord.UNKNOWN, new ReaderConnectionInfoType());
        map.put(StatusWord.WRONG_DATA, new ReaderConnectionInfoType());
        map.put(StatusWord.WRONG_LENGTH, new ReaderConnectionInfoType());
        map.put(StatusWord.WRONG_P1P2, new ReaderConnectionInfoType());
    }

    private ReaderConnectionInfoType() {
        super(str, i);
    }

    public static ReaderConnectionInfoType fromStatusWord(StatusWord statusWord) {
        ReaderConnectionInfoType readerConnectionInfoType = statusWordMap.get(statusWord);
        return readerConnectionInfoType != null ? readerConnectionInfoType : INFO_NO_INFO;
    }

    public static ReaderConnectionInfoType valueOf(String str) {
        return (ReaderConnectionInfoType) Enum.valueOf(ReaderConnectionInfoType.class, str);
    }

    public static ReaderConnectionInfoType[] values() {
        return (ReaderConnectionInfoType[]) $VALUES.clone();
    }
}
