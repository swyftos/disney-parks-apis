package com.looksery.sdk.domain;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.snap.camerakit.internal.c21;
import com.snap.camerakit.internal.t42;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class LensDescriptor {
    private final ApiLevel mApiLevel;
    private final int mChainGroup;
    private final LensFormat mFormat;
    private final boolean mIsWarmup;
    private final byte[] mLaunchMetadata;
    private final String mLensId;
    public final long mLensStudioDevFlags;
    private final Integer mPersistentStorageSize;
    private final UserDataAccess mPublicApiUserDataAccess;
    private final int mRenderOrder;
    private final String mResourcesPath;
    private final Integer mSeed;

    public static final class Builder {
        public static final int kUnspecifiedChainGroup = -1;
        public static final int kUnspecifiedRenderOrder = -1;
        private ApiLevel mApiLevel;
        private int mChainGroup;
        private final LensFormat mFormat;
        private boolean mIsWarmup;
        private byte[] mLaunchMetadata;
        private final String mLensId;
        private long mLensStudioDevFlags;
        private Integer mPersistentStorageSize;
        private UserDataAccess mPublicApiUserDataAccess;
        private int mRenderOrder;
        private final String mResourcesPath;
        private Integer mSeed;

        public LensDescriptor build() {
            return new LensDescriptor(this);
        }

        public Builder setChainGroup(int i) {
            this.mChainGroup = i;
            return this;
        }

        @Deprecated
        public Builder setIs3rdParty(boolean z) {
            this.mApiLevel = z ? ApiLevel.PUBLIC : ApiLevel.PRIVATE;
            return this;
        }

        public Builder setIsWarmup(boolean z) {
            this.mIsWarmup = z;
            return this;
        }

        public Builder setLaunchMetadata(byte[] bArr) {
            this.mLaunchMetadata = bArr;
            return this;
        }

        public Builder setLensApiLevel(ApiLevel apiLevel) {
            this.mApiLevel = apiLevel;
            return this;
        }

        public Builder setLensStudioDevFlags(long j) {
            this.mLensStudioDevFlags = j;
            return this;
        }

        public Builder setPersistentStorageSize(int i) {
            this.mPersistentStorageSize = Integer.valueOf(i);
            return this;
        }

        public Builder setPublicApiUserDataAccess(UserDataAccess userDataAccess) {
            this.mPublicApiUserDataAccess = userDataAccess;
            return this;
        }

        public Builder setRenderOrder(int i) {
            this.mRenderOrder = i;
            return this;
        }

        public Builder setSeed(int i) {
            this.mSeed = Integer.valueOf(i);
            return this;
        }

        private Builder(String str, String str2, LensFormat lensFormat, int i, int i2) {
            this.mRenderOrder = -1;
            this.mChainGroup = -1;
            this.mLaunchMetadata = null;
            this.mApiLevel = ApiLevel.PRIVATE;
            this.mPublicApiUserDataAccess = UserDataAccess.UNRESTRICTED;
            this.mSeed = null;
            this.mLensStudioDevFlags = LensStudioDevFlags.NONE.type;
            this.mPersistentStorageSize = null;
            this.mIsWarmup = false;
            this.mLensId = str;
            this.mResourcesPath = str2;
            this.mFormat = lensFormat;
            this.mRenderOrder = i;
            this.mChainGroup = i2;
        }
    }

    public static Builder newBuilder(String str, String str2) {
        return new Builder(str, str2, LensFormat.DIRECTORY, -1, -1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LensDescriptor.class != obj.getClass()) {
            return false;
        }
        LensDescriptor lensDescriptor = (LensDescriptor) obj;
        if (!this.mLensId.equals(lensDescriptor.mLensId) || !this.mResourcesPath.equals(lensDescriptor.mResourcesPath) || !this.mFormat.equals(lensDescriptor.mFormat) || !this.mApiLevel.equals(lensDescriptor.mApiLevel) || !this.mPublicApiUserDataAccess.equals(lensDescriptor.mPublicApiUserDataAccess)) {
            return false;
        }
        Integer num = this.mSeed;
        if (num != null) {
            if (!num.equals(lensDescriptor.mSeed)) {
                return false;
            }
        } else if (lensDescriptor.mSeed != null) {
            return false;
        }
        Integer num2 = this.mPersistentStorageSize;
        if (num2 != null) {
            if (!num2.equals(lensDescriptor.mPersistentStorageSize)) {
                return false;
            }
        } else if (lensDescriptor.mPersistentStorageSize != null) {
            return false;
        }
        if (this.mLensStudioDevFlags == lensDescriptor.mLensStudioDevFlags && this.mIsWarmup == lensDescriptor.mIsWarmup) {
            return Arrays.equals(this.mLaunchMetadata, lensDescriptor.mLaunchMetadata);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.mFormat.hashCode() + c21.a(this.mResourcesPath, this.mLensId.hashCode() * 31, 31)) * 31;
        byte[] bArr = this.mLaunchMetadata;
        int iHashCode2 = (this.mPublicApiUserDataAccess.hashCode() + ((this.mApiLevel.hashCode() + ((iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31)) * 31)) * 31;
        Integer num = this.mSeed;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + (this.mLensStudioDevFlags != LensStudioDevFlags.NONE.type ? 1 : 0)) * 31;
        Integer num2 = this.mPersistentStorageSize;
        return ((iHashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.mIsWarmup ? 1 : 0);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LensDescriptor{mLensId='");
        sb.append(this.mLensId);
        sb.append("', mResourcesPath=");
        sb.append(this.mResourcesPath);
        sb.append(", mFormat=");
        sb.append(this.mFormat);
        sb.append(", mApiLevel=");
        sb.append(this.mApiLevel);
        sb.append(", mPublicApiUserDataAccess=");
        sb.append(this.mPublicApiUserDataAccess);
        sb.append(", mLaunchMetadata=");
        if (this.mLaunchMetadata != null) {
            str = "size " + this.mLaunchMetadata.length;
        } else {
            str = SafeJsonPrimitive.NULL_STRING;
        }
        sb.append(str);
        sb.append(", mRenderOrder=");
        sb.append(this.mRenderOrder);
        sb.append(", mChainGroup=");
        sb.append(this.mChainGroup);
        sb.append(", mSeed=");
        sb.append(String.valueOf(this.mSeed));
        sb.append(", mLensStudioDevFlags=");
        sb.append(this.mLensStudioDevFlags);
        sb.append(", mPersistentStorageSize=");
        sb.append(String.valueOf(this.mPersistentStorageSize));
        sb.append(", mIsWarmup=");
        return t42.a(sb, this.mIsWarmup, '}');
    }

    private LensDescriptor(Builder builder) {
        this.mLensId = builder.mLensId;
        this.mResourcesPath = builder.mResourcesPath;
        this.mFormat = builder.mFormat;
        this.mRenderOrder = builder.mRenderOrder;
        this.mChainGroup = builder.mChainGroup;
        this.mLaunchMetadata = builder.mLaunchMetadata;
        this.mApiLevel = builder.mApiLevel;
        this.mPublicApiUserDataAccess = builder.mPublicApiUserDataAccess;
        this.mSeed = builder.mSeed;
        this.mLensStudioDevFlags = builder.mLensStudioDevFlags;
        this.mPersistentStorageSize = builder.mPersistentStorageSize;
        this.mIsWarmup = builder.mIsWarmup;
    }

    public static Builder newBuilder(String str, String str2, LensFormat lensFormat) {
        return new Builder(str, str2, lensFormat, -1, -1);
    }

    public static Builder newBuilder(String str, String str2, LensFormat lensFormat, int i, int i2) {
        return new Builder(str, str2, lensFormat, i, i2);
    }
}
