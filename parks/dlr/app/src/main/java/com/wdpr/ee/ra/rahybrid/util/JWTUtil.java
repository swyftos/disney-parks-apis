package com.wdpr.ee.ra.rahybrid.util;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import ao0.g;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.contentbundle.model.ContentManifestModel;
import com.wdpr.ee.ra.rahybrid.contentbundle.model.ContentManifestModel.Resource;
import com.wdpr.ee.ra.rahybrid.model.HybridWebContentSyncConfig;
import com.wdpr.ee.ra.rahybrid.webContentSync.PublicKeyReadException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.EncodedKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import op0.c;
import up0.j;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class JWTUtil {
    private static final String TAG = "JWTUtil";

    public static byte[] convertPEMStringToByteArray(String str) throws IOException {
        return readReaderFromPEMFormatIntoByteArray(new StringReader(str));
    }

    public static byte[] getByteArray(Context context, String str, HybridWebContentSyncConfig hybridWebContentSyncConfig) {
        String publicKey = hybridWebContentSyncConfig.getPublicKey();
        if (TextUtils.isEmpty(publicKey)) {
            return getPublicKeyFromAssetsIfExists(context, str);
        }
        try {
            return convertPEMStringToByteArray(publicKey);
        } catch (Exception e) {
            RAHybridLog.e(TAG, e.getLocalizedMessage(), e);
            return null;
        }
    }

    protected static KeyFactory getKeyFactory(String str) throws NoSuchAlgorithmException {
        return KeyFactory.getInstance(str);
    }

    protected static EncodedKeySpec getKeySpecFromKeyBytes(byte[] bArr) {
        return new X509EncodedKeySpec(bArr);
    }

    public static byte[] getPublicKeyFromAssetsIfExists(Context context, String str) {
        try {
            return readPEMAssetFileIntoByteArray(context, str + Constants.PEM_FILE_EXTENSION);
        } catch (IOException e) {
            RAHybridLog.e(TAG, e.getLocalizedMessage(), e);
            return null;
        }
    }

    public static PublicKey getPublicKeyFromString(String str) throws InvalidKeySpecException, NoSuchAlgorithmException, IOException {
        if (!TextUtils.isEmpty(str)) {
            return getRSAPublicKeyFromByteArray(convertPEMStringToByteArray(str));
        }
        RAHybridLog.e(TAG, "Public key given is empty string");
        return null;
    }

    public static String getPublicKeyStringFromAssetsIfExists(Context context, String str) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str + Constants.PEM_FILE_EXTENSION);
            try {
                String strA = g.A(inputStreamOpen);
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return strA;
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            RAHybridLog.e(TAG, e.getLocalizedMessage(), e);
            return null;
        }
    }

    public static PublicKey getRSAPublicKeyFromByteArray(byte[] bArr) throws InvalidKeySpecException, NoSuchAlgorithmException, IOException {
        if (bArr != null) {
            return getKeyFactory(Constants.RSA_ALGORITHM).generatePublic(getKeySpecFromKeyBytes(bArr));
        }
        throw new PublicKeyReadException("RSA byte array of public key null");
    }

    public static HashSet<ContentManifestModel.Resource> getSetFromArrayList(List<LinkedHashMap<String, String>> list) {
        HashSet<ContentManifestModel.Resource> hashSet = new HashSet<>();
        if (list != null && !list.isEmpty()) {
            for (LinkedHashMap<String, String> linkedHashMap : list) {
                ContentManifestModel.Resource resource = new ContentManifestModel().new Resource();
                resource.setMd5(linkedHashMap.get(Constants.resourceMD5Key));
                resource.setPath(linkedHashMap.get(Constants.resourcePathKey));
                hashSet.add(resource);
            }
        }
        return hashSet;
    }

    protected static byte[] readPEMAssetFileIntoByteArray(Context context, String str) throws IOException {
        return readReaderFromPEMFormatIntoByteArray(new InputStreamReader(context.getAssets().open(str)));
    }

    public static PublicKey readRSAPublicKeyFromPemKeyNameInAssets(Context context, String str) throws InvalidKeySpecException, NoSuchAlgorithmException, IOException {
        byte[] pEMAssetFileIntoByteArray = readPEMAssetFileIntoByteArray(context, str);
        if (pEMAssetFileIntoByteArray != null) {
            return getRSAPublicKeyFromByteArray(pEMAssetFileIntoByteArray);
        }
        throw new PublicKeyReadException("Key bytes null");
    }

    protected static byte[] readReaderFromPEMFormatIntoByteArray(Reader reader) throws IOException {
        if (reader == null) {
            throw new PublicKeyReadException("Public Key input reader null");
        }
        BufferedReader bufferedReader = new BufferedReader(reader);
        String str = Utils.Str.EMPTY_STRING;
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return Base64.decode(str.replace("-----BEGIN PUBLIC KEY-----\n", Utils.Str.EMPTY_STRING).replace("-----END PUBLIC KEY-----", Utils.Str.EMPTY_STRING), 0);
            }
            str = str + line + "\n";
        }
    }

    public static boolean validateManifest(Map<String, Object> map, ContentManifestModel contentManifestModel) {
        try {
            return contentManifestModel.contentUrlMatches((String) map.get(Constants.contentURLKey)) && contentManifestModel.versionMatches((String) map.get(Constants.versionKey)) && contentManifestModel.userAgentMatches((String) map.get(Constants.userAgentKey)) && contentManifestModel.resourcesMatches(getSetFromArrayList((List) map.get(Constants.resourcesKey)));
        } catch (ClassCastException e) {
            RAHybridLog.e(TAG, "unexpected type in manifestFromJWT map", e);
            return false;
        }
    }

    public static boolean validateToken(ContentManifestModel contentManifestModel, byte[] bArr) {
        if (contentManifestModel == null) {
            return false;
        }
        try {
            Map mapE = new j().b(30).d(getRSAPublicKeyFromByteArray(bArr)).c(new c(c.b.WHITELIST, new String[]{"RS256"})).a().d(contentManifestModel.getHashJwt()).e();
            RAHybridLog.i(TAG, "JWT verified");
            return mapE != null && validateManifest(mapE, contentManifestModel);
        } catch (Exception e) {
            RAHybridLog.e(TAG, "Invalid token or an error occurred", e);
            return false;
        }
    }
}
