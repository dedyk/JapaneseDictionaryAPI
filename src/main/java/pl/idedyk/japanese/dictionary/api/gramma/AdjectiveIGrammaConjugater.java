package pl.idedyk.japanese.dictionary.api.gramma;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import pl.idedyk.japanese.dictionary.api.dto.DictionaryEntryType;
import pl.idedyk.japanese.dictionary.api.gramma.dto.GrammaFormConjugateGroupType;
import pl.idedyk.japanese.dictionary.api.gramma.dto.GrammaFormConjugateGroupTypeElements;
import pl.idedyk.japanese.dictionary.api.gramma.dto.GrammaFormConjugateRequest;
import pl.idedyk.japanese.dictionary.api.gramma.dto.GrammaFormConjugateResult;
import pl.idedyk.japanese.dictionary.api.gramma.dto.GrammaFormConjugateResultType;
import pl.idedyk.japanese.dictionary.api.grammaexample.GrammaExampleHelper;

public class AdjectiveIGrammaConjugater {

	public static List<GrammaFormConjugateGroupTypeElements> makeAll(GrammaFormConjugateRequest grammaFormConjugateRequest, 
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache, boolean addVirtual) {

		if (isKanaI(grammaFormConjugateRequest) == true) { // nie liczymy dla i dla kany
			return null;
		}
		
		// validate DictionaryEntry
		validateDictionaryEntry(grammaFormConjugateRequest);
		
		List<GrammaFormConjugateGroupTypeElements> result = new ArrayList<GrammaFormConjugateGroupTypeElements>();

		// forma formalna
		GrammaFormConjugateGroupTypeElements formal = new GrammaFormConjugateGroupTypeElements();

		formal.setGrammaFormConjugateGroupType(GrammaFormConjugateGroupType.ADJECTIVE_I_FORMAL);

		formal.getGrammaFormConjugateResults().add(makeFormalPresentForm(grammaFormConjugateRequest));
		formal.getGrammaFormConjugateResults().add(makeFormalPresentNegativeForm(grammaFormConjugateRequest));
		formal.getGrammaFormConjugateResults().add(makeFormalPastForm(grammaFormConjugateRequest));
		formal.getGrammaFormConjugateResults().add(makeFormalPastNegativeForm(grammaFormConjugateRequest));

		result.add(formal);

		// forma nieformalna (prosta)
		GrammaFormConjugateGroupTypeElements informal = new GrammaFormConjugateGroupTypeElements();

		informal.setGrammaFormConjugateGroupType(GrammaFormConjugateGroupType.ADJECTIVE_I_INFORMAL);

		informal.getGrammaFormConjugateResults().add(makeInformalPresentForm(grammaFormConjugateRequest));
		informal.getGrammaFormConjugateResults().add(makeInformalPresentNegativeForm(grammaFormConjugateRequest));
		informal.getGrammaFormConjugateResults().add(makeInformalPastForm(grammaFormConjugateRequest));
		informal.getGrammaFormConjugateResults().add(makeInformalPastNegativeForm(grammaFormConjugateRequest));

		result.add(informal);
		
		// forma przyslowkowa
		GrammaFormConjugateGroupTypeElements adverbForm = new GrammaFormConjugateGroupTypeElements();
		
		adverbForm.setGrammaFormConjugateGroupType(GrammaFormConjugateGroupType.ADJECTIVE_I_ADVERB);
		
		adverbForm.getGrammaFormConjugateResults().add(makeAdverbForm(grammaFormConjugateRequest));
		
		result.add(adverbForm);
		
		// forma te
		GrammaFormConjugateGroupTypeElements teForm = new GrammaFormConjugateGroupTypeElements();
		
		teForm.setGrammaFormConjugateGroupType(GrammaFormConjugateGroupType.ADJECTIVE_I_TE);
		
		teForm.getGrammaFormConjugateResults().add(makeTeForm(grammaFormConjugateRequest));
		teForm.getGrammaFormConjugateResults().add(makeNegativeTeForm(grammaFormConjugateRequest));
		
		result.add(teForm);
		
		// forma ba
		GrammaFormConjugateGroupTypeElements baForm = new GrammaFormConjugateGroupTypeElements();
		
		baForm.setGrammaFormConjugateGroupType(GrammaFormConjugateGroupType.ADJECTIVE_I_BA);
		
		baForm.getGrammaFormConjugateResults().add(makeBaAffirmativeForm(grammaFormConjugateRequest));
		baForm.getGrammaFormConjugateResults().add(makeBaNegativeForm(grammaFormConjugateRequest));
		
		result.add(baForm);
		
		// forma honoryfikatywna
		GrammaFormConjugateGroupTypeElements keigoForm = new GrammaFormConjugateGroupTypeElements();
		
		keigoForm.setGrammaFormConjugateGroupType(GrammaFormConjugateGroupType.ADJECTIVE_I_KEIGO);
		
		keigoForm.getGrammaFormConjugateResults().add(makeKeigoLowForm(grammaFormConjugateRequest));
		
		result.add(keigoForm);
		
		// caching
		for (GrammaFormConjugateGroupTypeElements grammaFormConjugateGroupTypeElements : result) {
			
			List<GrammaFormConjugateResult> grammaFormConjugateResults = grammaFormConjugateGroupTypeElements.getGrammaFormConjugateResults();
			
			for (GrammaFormConjugateResult grammaFormConjugateResult : grammaFormConjugateResults) {
				grammaFormCache.put(grammaFormConjugateResult.getResultType(), grammaFormConjugateResult);
			}
		}
		
		// virtual
		GrammaFormConjugateResult virtualForm = makeVirtualForm(grammaFormConjugateRequest);
		
		grammaFormCache.put(virtualForm.getResultType(), virtualForm);

		return result;		
	}

	private static GrammaFormConjugateResult makeVirtualForm(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		
		// wirtualna metoda bez "i" na koncu i ewentualne przerobienie ii na yoi
		
		GrammaFormConjugateResult virtualForm = makeAdjectiveGrammaConjugateForm(grammaFormConjugateRequest, GrammaFormConjugateResultType.ADJECTIVE_I_VIRTUAL,
				"", "");
				
		return virtualForm;
	}

	private static GrammaFormConjugateResult makeFormalPresentForm(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		// czas terazniejszy, twierdzenie, forma formalna, -i desu

		final String postfixKana = "いです";
		final String postfixRomaji = "i desu";

		return makeAdjectiveGrammaConjugateForm(grammaFormConjugateRequest, GrammaFormConjugateResultType.ADJECTIVE_I_FORMAL_PRESENT,
				postfixKana, postfixRomaji);
	}

	private static GrammaFormConjugateResult makeFormalPresentNegativeForm(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		// czas terazniejszy, przeczenie, forma formalna (prosta), -kunai desu

		final String postfixKana = "くないです";
		final String postfixRomaji = "kunai desu";

		GrammaFormConjugateResult grammaFormConjugateResult = makeAdjectiveGrammaConjugateForm(grammaFormConjugateRequest, GrammaFormConjugateResultType.ADJECTIVE_I_FORMAL_PRESENT_NEGATIVE,
				postfixKana, postfixRomaji);
		
		// alternative
		grammaFormConjugateResult.setAlternative(makeFormalPresentNegativeForm2(grammaFormConjugateRequest));
		
		return grammaFormConjugateResult;
	}

	private static GrammaFormConjugateResult makeFormalPresentNegativeForm2(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		// czas terazniejszy, przeczenie, forma formalna (prosta), -ku arimasen

		final String postfixKana = "くありません";
		final String postfixRomaji = "ku arimasen";

		return makeAdjectiveGrammaConjugateForm(grammaFormConjugateRequest, GrammaFormConjugateResultType.ADJECTIVE_I_FORMAL_PRESENT_NEGATIVE,
				postfixKana, postfixRomaji);
	}
	
	private static GrammaFormConjugateResult makeFormalPastForm(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		// czas przesly, twierdzenie, forma formalna, -katta desu

		final String postfixKana = "かったです";
		final String postfixRomaji = "katta desu";

		return makeAdjectiveGrammaConjugateForm(grammaFormConjugateRequest, GrammaFormConjugateResultType.ADJECTIVE_I_FORMAL_PAST,
				postfixKana, postfixRomaji);
	}

	private static GrammaFormConjugateResult makeFormalPastNegativeForm(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		// czas przesly, przeczenie, forma formalna, -ku nakatta desu

		final String postfixKana = "くなかったです";
		final String postfixRomaji = "kunakatta desu";

		GrammaFormConjugateResult grammaFormConjugateResult = makeAdjectiveGrammaConjugateForm(grammaFormConjugateRequest, GrammaFormConjugateResultType.ADJECTIVE_I_FORMAL_PAST_NEGATIVE,
				postfixKana, postfixRomaji);
		
		// alternative
		grammaFormConjugateResult.setAlternative(makeFormalPastNegativeForm2(grammaFormConjugateRequest));
		
		return grammaFormConjugateResult;
	}

	private static GrammaFormConjugateResult makeFormalPastNegativeForm2(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		// czas przesly, przeczenie, forma formalna, -ku arimasen deshita
		
		final String postfixKana = "くありませんでした";
		final String postfixRomaji = "ku arimasen deshita";

		return makeAdjectiveGrammaConjugateForm(grammaFormConjugateRequest, GrammaFormConjugateResultType.ADJECTIVE_I_FORMAL_PAST_NEGATIVE,
				postfixKana, postfixRomaji);
	}
	
	private static GrammaFormConjugateResult makeInformalPresentForm(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		// czas terazniejszy, twierdzenie, forma nieformalna (prosta), -i

		final String postfixKana = "い";
		final String postfixRomaji = "i";

		return makeAdjectiveGrammaConjugateForm(grammaFormConjugateRequest, GrammaFormConjugateResultType.ADJECTIVE_I_INFORMAL_PRESENT,
				postfixKana, postfixRomaji);
	}

	private static GrammaFormConjugateResult makeInformalPresentNegativeForm(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		
		// czas terazniejszy, przeczenie, forma nieformalna (prosta), -kunai

		final String postfixKana = "くない";
		final String postfixRomaji = "kunai";

		GrammaFormConjugateResult grammaFormConjugateResult = makeAdjectiveGrammaConjugateForm(grammaFormConjugateRequest, GrammaFormConjugateResultType.ADJECTIVE_I_INFORMAL_PRESENT_NEGATIVE,
				postfixKana, postfixRomaji);
				
		return grammaFormConjugateResult;
	}

	private static GrammaFormConjugateResult makeInformalPastForm(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		
		// czas przesly, twierdzenie, forma nieformalna (prosta), -katta

		final String postfixKana = "かった";
		final String postfixRomaji = "katta";

		GrammaFormConjugateResult grammaFormConjugateResult = makeAdjectiveGrammaConjugateForm(grammaFormConjugateRequest, GrammaFormConjugateResultType.ADJECTIVE_I_INFORMAL_PAST,
				postfixKana, postfixRomaji);
				
		return grammaFormConjugateResult;
	}

	private static GrammaFormConjugateResult makeInformalPastNegativeForm(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		// czas przesly, przeczenie, forma nieformalna (prosta), -ku nakatta

		final String postfixKana = "くなかった";
		final String postfixRomaji = "kunakatta";

		return makeAdjectiveGrammaConjugateForm(grammaFormConjugateRequest, GrammaFormConjugateResultType.ADJECTIVE_I_INFORMAL_PAST_NEGATIVE,
				postfixKana, postfixRomaji);
	}

	private static GrammaFormConjugateResult makeAdjectiveGrammaConjugateForm(GrammaFormConjugateRequest grammaFormConjugateRequest, 
			GrammaFormConjugateResultType grammaFormConjugateResultType, String postfixKana, String postfixRomaji) {

		// make common
		GrammaFormConjugateResult result = makeCommon(grammaFormConjugateRequest);

		result.setResultType(grammaFormConjugateResultType);

		String kanji = grammaFormConjugateRequest.getKanji();

		if (kanji != null) {
			kanji = getKanaToConjugate(kanji, grammaFormConjugateRequest.getRomaji(), grammaFormConjugateResultType);
			
			result.setKanji(removeLastChar(kanji) + postfixKana);
		}

		String kana = grammaFormConjugateRequest.getKana();
		kana = getKanaToConjugate(kana, grammaFormConjugateRequest.getRomaji(), grammaFormConjugateResultType);
		result.setKana(removeLastChar(kana) + postfixKana);		

		String romaji = grammaFormConjugateRequest.getRomaji();
		romaji = getRomajiToConjugate(romaji, grammaFormConjugateResultType);
		result.setRomaji(removeLastChar(romaji) + postfixRomaji);

		return result; 
	}

	private static String getKanaToConjugate(String kana, String romaji, GrammaFormConjugateResultType grammaFormConjugateResultType) {

		if (grammaFormConjugateResultType != GrammaFormConjugateResultType.ADJECTIVE_I_FORMAL_PRESENT && 
				grammaFormConjugateResultType != GrammaFormConjugateResultType.ADJECTIVE_I_INFORMAL_PRESENT) {

			if (kana.endsWith("いい") == true) {
				
				if (romaji.equals("ii") == true || romaji.endsWith(" ii") == true) {
					return kana.substring(0, kana.length() - 2) + "よい";
				}
			}
		}

		return kana;
	}

	private static String getRomajiToConjugate(String romaji, GrammaFormConjugateResultType grammaFormConjugateResultType) {

		if (grammaFormConjugateResultType != GrammaFormConjugateResultType.ADJECTIVE_I_FORMAL_PRESENT && 
				grammaFormConjugateResultType != GrammaFormConjugateResultType.ADJECTIVE_I_INFORMAL_PRESENT) {

			if (romaji.equals("ii") == true || romaji.endsWith(" ii") == true) {
				return romaji.substring(0, romaji.length() - 2) + "yoi";
			}
		}

		return romaji;
	}

	private static GrammaFormConjugateResult makeCommon(GrammaFormConjugateRequest grammaFormConjugateRequest) {

		// create result
		GrammaFormConjugateResult result = new GrammaFormConjugateResult();

		result.setPrefixKana(grammaFormConjugateRequest.getPrefixKana());
		result.setPrefixRomaji(grammaFormConjugateRequest.getPrefixRomaji());
		
		return result;
	}

	private static String removeLastChar(String text) {
		return text.substring(0, text.length() - 1);
	}

	private static void validateDictionaryEntry(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		
		List<DictionaryEntryType> dictionaryEntryTypeList = grammaFormConjugateRequest.getDictionaryEntryTypeList();

		if (dictionaryEntryTypeList.contains(DictionaryEntryType.WORD_ADJECTIVE_I) == false) {
			throw new RuntimeException("dictionaryEntryType != DictionaryEntryType.WORD_ADJECTIVE_I: " + dictionaryEntryTypeList);
		}

		String kanji = grammaFormConjugateRequest.getKanji();

		if (kanji != null && kanji.endsWith("い") == false) {
			throw new RuntimeException("kanji.endsWith(い) == false: " + kanji);
		}

		String kana = grammaFormConjugateRequest.getKana();

		if (kana.endsWith("い") == false) {
			throw new RuntimeException("currentKana.endsWith(い) == false: " + kana);
		}			

		String romaji = grammaFormConjugateRequest.getRomaji();

		if (romaji.endsWith("i") == false) {
			throw new RuntimeException("currentRomaji.endsWith(i) == false: " + romaji);
		}
	}
	
	private static GrammaFormConjugateResult makeBaAffirmativeForm(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		final String postfixKana1 = "ければ";
		final String postfixRomaji1 = "kereba";

		GrammaFormConjugateResult adjectiveGrammaConjugateForm1 = makeAdjectiveGrammaConjugateForm(grammaFormConjugateRequest, GrammaFormConjugateResultType.ADJECTIVE_I_BA_AFFIRMATIVE,
				postfixKana1, postfixRomaji1);
		
		// potoczna
		final String postfixKana2 = "けりゃ";
		final String postfixRomaji2 = "kerya";

		GrammaFormConjugateResult adjectiveGrammaConjugateForm2 = makeAdjectiveGrammaConjugateForm(grammaFormConjugateRequest, GrammaFormConjugateResultType.ADJECTIVE_I_BA_AFFIRMATIVE,
				postfixKana2, postfixRomaji2);
		
		adjectiveGrammaConjugateForm2.setInfo("Potocznie, często pojawia się w dialogach anime, mangi i codziennych rozmowach");
		
		adjectiveGrammaConjugateForm1.setAlternative(adjectiveGrammaConjugateForm2);
				
		return adjectiveGrammaConjugateForm1;
	}
	
	private static GrammaFormConjugateResult makeBaNegativeForm(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		final String postfixKana1 = "くなければ";
		final String postfixRomaji1 = "kunakereba";

		GrammaFormConjugateResult adjectiveGrammaConjugateForm1 = makeAdjectiveGrammaConjugateForm(grammaFormConjugateRequest, GrammaFormConjugateResultType.ADJECTIVE_I_BA_NEGATIVE,
				postfixKana1, postfixRomaji1);
		
		// potoczna
		final String postfixKana2 = "くなけりゃ";
		final String postfixRomaji2 = "kunakerya";

		GrammaFormConjugateResult adjectiveGrammaConjugateForm2 = makeAdjectiveGrammaConjugateForm(grammaFormConjugateRequest, GrammaFormConjugateResultType.ADJECTIVE_I_BA_NEGATIVE,
				postfixKana2, postfixRomaji2);
		
		adjectiveGrammaConjugateForm2.setInfo("Potocznie, często pojawia się w dialogach anime, mangi i codziennych rozmowach");
		
		adjectiveGrammaConjugateForm1.setAlternative(adjectiveGrammaConjugateForm2);
				
		return adjectiveGrammaConjugateForm1;
	}
	
	private static boolean isKanaI(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		
		String kanji = grammaFormConjugateRequest.getKanji();

		if (kanji != null && kanji.endsWith("イ") == true) {
			return true;
		}

		String kana = grammaFormConjugateRequest.getKana();
	
		if (kana.endsWith("イ") == true) {
			return true;
		}			
		
		return false;
	}
	
	private static GrammaFormConjugateResult makeAdverbForm(GrammaFormConjugateRequest grammaFormConjugateRequest) {
				
		GrammaFormConjugateResult virtualForm = makeAdjectiveGrammaConjugateForm(grammaFormConjugateRequest, GrammaFormConjugateResultType.ADJECTIVE_I_ADVERB,
				"く", "ku");
				
		return virtualForm;
	}

	
	private static GrammaFormConjugateResult makeTeForm(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		// forma te
		
		String postfixKana = "くて";
		String postfixRomaji = "kute";
		
		// make common
		GrammaFormConjugateResult result = makeCommon(grammaFormConjugateRequest);
		
		result.setResultType(GrammaFormConjugateResultType.ADJECTIVE_I_TE);
		
		String kanji = grammaFormConjugateRequest.getKanji();

		if (kanji != null) {
			kanji = getKanaToConjugate(kanji, grammaFormConjugateRequest.getRomaji(), GrammaFormConjugateResultType.ADJECTIVE_I_TE);
			
			result.setKanji(removeLastChar(kanji) + postfixKana);
		}

		String kana = grammaFormConjugateRequest.getKana();
		kana = getKanaToConjugate(kana, grammaFormConjugateRequest.getRomaji(), GrammaFormConjugateResultType.ADJECTIVE_I_TE);
		result.setKana(removeLastChar(kana) + postfixKana);		

		String romaji = grammaFormConjugateRequest.getRomaji();
		romaji = getRomajiToConjugate(romaji, GrammaFormConjugateResultType.ADJECTIVE_I_TE);
		result.setRomaji(removeLastChar(romaji) + postfixRomaji);		
		
		return result;
	}
	
	private static GrammaFormConjugateResult makeNegativeTeForm(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		// forma te
		
		String postfixKana = "くなくて";
		String postfixRomaji = "kunakute";
		
		// make common
		GrammaFormConjugateResult result = makeCommon(grammaFormConjugateRequest);
		
		result.setResultType(GrammaFormConjugateResultType.ADJECTIVE_I_TE_NEGATIVE);
		
		String kanji = grammaFormConjugateRequest.getKanji();

		if (kanji != null) {
			kanji = getKanaToConjugate(kanji, grammaFormConjugateRequest.getRomaji(), GrammaFormConjugateResultType.ADJECTIVE_I_TE_NEGATIVE);
			
			result.setKanji(removeLastChar(kanji) + postfixKana);
		}

		String kana = grammaFormConjugateRequest.getKana();
		kana = getKanaToConjugate(kana, grammaFormConjugateRequest.getRomaji(), GrammaFormConjugateResultType.ADJECTIVE_I_TE_NEGATIVE);
		result.setKana(removeLastChar(kana) + postfixKana);		

		String romaji = grammaFormConjugateRequest.getRomaji();
		romaji = getRomajiToConjugate(romaji, GrammaFormConjugateResultType.ADJECTIVE_I_TE_NEGATIVE);
		result.setRomaji(removeLastChar(romaji) + postfixRomaji);		
		
		return result;
	}
	
	private static GrammaFormConjugateResult makeKeigoLowForm(GrammaFormConjugateRequest grammaFormConjugateRequest) {
		
		// keigo low
		
		final String templateKanji1 = "%sでございます";
		final String templateKana1 = "%sでございます";
		final String templateRomaji1 = "%s de gozaimasu";
		
		GrammaFormConjugateResult result = GrammaExampleHelper.makeSimpleTemplateGrammaFormConjugateResult(grammaFormConjugateRequest, templateKanji1, templateKana1, templateRomaji1, true);
		
		result.setResultType(GrammaFormConjugateResultType.ADJECTIVE_I_KEIGO_LOW);
		
		final String templateKanji2 = "%sでござる";
		final String templateKana2 = "%sでござる";
		final String templateRomaji2 = "%s de gozaru";
		
		GrammaFormConjugateResult alternative = GrammaExampleHelper.makeSimpleTemplateGrammaFormConjugateResult(grammaFormConjugateRequest, templateKanji2, templateKana2, templateRomaji2, true);

		alternative.setResultType(GrammaFormConjugateResultType.ADJECTIVE_I_KEIGO_LOW);
		
		result.setAlternative(alternative);
		
		return result;
	}
}
