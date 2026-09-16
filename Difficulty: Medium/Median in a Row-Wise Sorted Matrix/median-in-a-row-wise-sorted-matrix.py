class Solution:
    
    def upper_bound(self, arr, x):
           low, high = 0, len(arr) - 1
           ans = len(arr) 
           while low <= high:
               mid = (low + high) // 2
               if arr[mid] > x:
                   ans = mid      
                   high = mid - 1 
               else:
                   low = mid + 1  
           return ans
           
    def smallerEquals(self, mat: list[list[int]], x: int) -> int:
        ans=0
        for row in mat:
            temp=self.upper_bound(row,x)
            ans+=temp
        return ans
    
    
    def median(self, mat):
        n,m=len(mat),len(mat[0])
        low = float('inf')
        high = float('-inf')
        for i in range(n):
            low = min(low, mat[i][0])
            high = max(high, mat[i][m - 1])
        # print(low)
        # print(high)
        req=m*n//2
        while low<=high :
            mid=low+(high-low)//2
            smallerEqual=self.smallerEquals(mat,mid)
            if(smallerEqual<=req):
                low=mid+1
            
            else:
                high=mid-1
        
        return low
            
            
                
            
            
            
    	
    	