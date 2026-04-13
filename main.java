import java.util.*;
public class Main
{
	public static void main(String[] args) {
		int arr[]={2,4,5,4,2};
		int left=0;
		boolean isPalindrome=true;
		int right=arr.length-1;
		while(left<right){
		    if(arr[left]!=arr[right]){
		        isPalindrome=false;
		        break;
		    }
		    left++;
		    right--;
		}
		System.out.print(isPalindrome);
	}}
