import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import org.json.simple.JSONObject;


public class MakeAESKey {

	public static void main(String[] args) throws InvalidKeyException, UnsupportedEncodingException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException, InvalidAlgorithmParameterException {
		// TODO Auto-generated method stub
		EncDecSupportUtil encDecUtil = new EncDecSupportUtil();
		String ivKey = "Z7rYw4mGqH1tS9eP"; //초기화 벡터
		String encKey = "a9QpX3vLkT2bN8cD"; //암호화 키
		
		// 유저키
		String userKey = "sanhakinSBC01";  // 인력지원사업참여현황
		
		SimpleDateFormat fmt = new SimpleDateFormat("yyyyMMddHH");
		Date date = new Date();
		String strDate = fmt.format(date);
//		System.out.println("date : " + strDate);
		String plainToken = userKey + strDate;
		System.out.println("token :" + plainToken);
		JSONObject dataJson = new JSONObject();
		JSONObject parentJson = new JSONObject();
		
		//generate key
		String hexToken = encDecUtil.EncryptAesStringToHex(encKey, ivKey, plainToken);
		// Add Key in JsonObject
		dataJson.put("token", hexToken.toString());
		parentJson.put("DATA", dataJson);
		System.out.println("[plainToken] : " + plainToken);
		System.out.println("[parentJson] : " + parentJson.toString());
		System.out.println("[hexToken] : " + hexToken);
		
		//decrypt key
		String originalToken = encDecUtil.DecryptAesStringToHex(encKey, ivKey, hexToken);
		System.out.println("[originalToken] : " + originalToken);
	}
}