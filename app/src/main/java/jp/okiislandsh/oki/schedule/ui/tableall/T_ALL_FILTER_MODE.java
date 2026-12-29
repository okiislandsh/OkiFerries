package jp.okiislandsh.oki.schedule.ui.tableall;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

/** TableAllFragmentのフィルタ方法 */
public enum T_ALL_FILTER_MODE implements Parcelable {
    KISEN_FERRY, KISEN_FAST, NAIKOU_DOZEN, NAIKOU_ISOKAZE,
    /** DATEの時、日付が利用可能 */
    DATE,
    EX_FILTER;

    public int toSerialize() {
        return ordinal();
    }

    public static @NonNull T_ALL_FILTER_MODE parse(int serialValue) {
        try {
            return T_ALL_FILTER_MODE.values()[serialValue];
        }catch (Exception e){
            return DATE;
        }
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(toSerialize());
    }

    public static final Creator<T_ALL_FILTER_MODE> CREATOR = new Creator<T_ALL_FILTER_MODE>() {
        @Override
        public T_ALL_FILTER_MODE createFromParcel(Parcel source) {
            return parse(source.readInt());
        }

        @Override
        public T_ALL_FILTER_MODE[] newArray(int size) {
            return new T_ALL_FILTER_MODE[size];
        }
    };

}
